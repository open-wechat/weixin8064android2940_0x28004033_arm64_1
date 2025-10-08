package com.tencent.tav.core;

import android.view.Surface;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.tav.asset.MetadataItem;
import com.tencent.tav.core.AssetWriterInput;
import com.tencent.tav.core.parallel.info.PipelineIndicatorInfo;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.CodecHelper;
import com.tencent.tav.decoder.EncoderWriter;
import com.tencent.tav.decoder.IEncoderFactory;
import com.tencent.tav.decoder.RenderContext;
import com.tencent.tav.decoder.RenderContextParams;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.report.AverageTimeReporter;
import com.tencent.wcdb.core.Database;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class AssetWriter implements AssetWriterInput.StatusListener, IAssetWriter {
    public static final int MAX_BIT_RATE = 8000000;
    private static final String TAG = "AssetWriter";
    private List<Integer> availableMediaTypes;
    private String directoryForTemporaryFiles;
    private ExportConfig encodeOption;
    private EncoderWriter encoderWriter;
    private int errCode;
    private List<MetadataItem> metadata;
    private String outputFileType;
    private Surface rendSurface;
    private RenderContext renderContext;
    private RenderContextParams renderContextParams;
    private boolean shouldOptimizeForNetworkUse;
    private AssetWriterStatus status;
    private String videoOutputPath;
    private List<AssetWriterInput> inputs = new ArrayList();
    private HashMap<AssetWriterInput, AssetWriterStatus> inputStatusHashMap = new HashMap<>();
    private CMTime startTime = new CMTime(0L);
    private CMTime endTime = new CMTime(Database.DictDefaultMatchValue);

    public AssetWriter(String str, String str2) {
        this.videoOutputPath = str;
        this.outputFileType = str2;
    }

    private void updateAssetStatus() {
        Iterator<AssetWriterInput> it = this.inputs.iterator();
        boolean z16 = true;
        while (true) {
            boolean z17 = false;
            if (!it.hasNext()) {
                break;
            }
            if (this.inputStatusHashMap.get(it.next()) == AssetWriterStatus.AssetWriterStatusCompleted) {
                z17 = true;
            }
            z16 &= z17;
        }
        if (z16) {
            this.status = AssetWriterStatus.AssetWriterStatusCancelled;
            return;
        }
        boolean z18 = true;
        for (AssetWriterInput assetWriterInput : this.inputs) {
            z18 &= this.inputStatusHashMap.get(assetWriterInput) == AssetWriterStatus.AssetWriterStatusWriting || this.inputStatusHashMap.get(assetWriterInput) == AssetWriterStatus.AssetWriterStatusCompleted;
        }
        if (z18) {
            this.status = AssetWriterStatus.AssetWriterStatusWriting;
            return;
        }
        Iterator<AssetWriterInput> it5 = this.inputs.iterator();
        while (it5.hasNext()) {
            AssetWriterStatus assetWriterStatus = this.inputStatusHashMap.get(it5.next());
            AssetWriterStatus assetWriterStatus2 = AssetWriterStatus.AssetWriterStatusFailed;
            if (assetWriterStatus == assetWriterStatus2) {
                this.status = assetWriterStatus2;
                return;
            }
        }
        Iterator<AssetWriterInput> it6 = this.inputs.iterator();
        while (it6.hasNext()) {
            AssetWriterStatus assetWriterStatus3 = this.inputStatusHashMap.get(it6.next());
            AssetWriterStatus assetWriterStatus4 = AssetWriterStatus.AssetWriterStatusCancelled;
            if (assetWriterStatus3 == assetWriterStatus4) {
                this.status = assetWriterStatus4;
                return;
            }
        }
    }

    public void addInput(AssetWriterInput assetWriterInput) {
        if (canAddInput(assetWriterInput)) {
            this.inputs.add(assetWriterInput);
            assetWriterInput.addStatusListener(this);
        }
    }

    public boolean canAddInput(AssetWriterInput assetWriterInput) {
        Iterator<AssetWriterInput> it = this.inputs.iterator();
        while (it.hasNext()) {
            if (it.next().getMediaType() == assetWriterInput.getMediaType()) {
                return false;
            }
        }
        return true;
    }

    public boolean canApplyOutputSettings(HashMap<String, Object> map, int i16) {
        if (i16 == 1) {
            return CodecHelper.checkVideoOutSupported(map.containsKey("width") ? ((Integer) map.get("width")).intValue() : -1, map.containsKey("height") ? ((Integer) map.get("height")).intValue() : -1, map.containsKey("frame-rate") ? ((Integer) map.get("frame-rate")).intValue() : 30, map.containsKey(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE) ? ((Integer) map.get(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE)).intValue() : 8000000, map.containsKey("mime") ? (String) map.get("mime") : "video/avc");
        }
        if (i16 != 2) {
            return false;
        }
        String str = map.containsKey("mime") ? (String) map.get("mime") : "audio/mp4a-latm";
        if (map.containsKey("aac-profile")) {
            ((Integer) map.get("aac-profile")).intValue();
        }
        return CodecHelper.checkAudioOutSupported(map.containsKey(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE) ? ((Integer) map.get(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE)).intValue() : 8000000, map.containsKey("channel-count") ? ((Integer) map.get("channel-count")).intValue() : 1, map.containsKey("sample-rate") ? ((Integer) map.get("sample-rate")).intValue() : 44100, str);
    }

    public void cancelWriting() {
        EncoderWriter encoderWriter = this.encoderWriter;
        if (encoderWriter != null) {
            encoderWriter.stop();
            this.encoderWriter = null;
        }
        Iterator<AssetWriterInput> it = this.inputs.iterator();
        while (it.hasNext()) {
            this.inputStatusHashMap.put(it.next(), AssetWriterStatus.AssetWriterStatusCancelled);
        }
        this.status = AssetWriterStatus.AssetWriterStatusCancelled;
    }

    public Surface createInputSurface() {
        EncoderWriter encoderWriter = this.encoderWriter;
        if (encoderWriter != null) {
            return encoderWriter.createInputSurface();
        }
        return null;
    }

    @Override // com.tencent.tav.core.IAssetWriter
    public EncoderWriter encoderWriter() {
        return this.encoderWriter;
    }

    public void endSessionAtSourceTime(CMTime cMTime) {
        this.endTime = cMTime;
    }

    public boolean finishWriting() {
        EncoderWriter encoderWriter = this.encoderWriter;
        boolean zStop = encoderWriter != null ? encoderWriter.stop() : false;
        this.status = AssetWriterStatus.AssetWriterStatusCompleted;
        RenderContext renderContext = this.renderContext;
        if (renderContext != null) {
            renderContext.release();
            this.renderContext = null;
        }
        Surface surface = this.rendSurface;
        if (surface != null) {
            surface.release();
            this.rendSurface = null;
        }
        return zStop;
    }

    public List<Integer> getAvailableMediaTypes() {
        return this.availableMediaTypes;
    }

    public String getDirectoryForTemporaryFiles() {
        return this.directoryForTemporaryFiles;
    }

    public AverageTimeReporter getEncodePerformance() {
        EncoderWriter encoderWriter = this.encoderWriter;
        if (encoderWriter != null) {
            return encoderWriter.getPerformance();
        }
        return null;
    }

    public int getErrCode() {
        return this.errCode;
    }

    public List<AssetWriterInput> getInputs() {
        return this.inputs;
    }

    public List<MetadataItem> getMetadata() {
        return this.metadata;
    }

    public String getOutputFileType() {
        return this.outputFileType;
    }

    public RenderContextParams getRenderContextParams() {
        return this.renderContextParams;
    }

    public AssetWriterStatus getStatus() {
        return this.status;
    }

    public String getVideoOutputPath() {
        return this.videoOutputPath;
    }

    public boolean isShouldOptimizeForNetworkUse() {
        return this.shouldOptimizeForNetworkUse;
    }

    public boolean prepareParallelSegmentInfo(PipelineIndicatorInfo pipelineIndicatorInfo) {
        EncoderWriter encoderWriter = this.encoderWriter;
        if (encoderWriter == null || pipelineIndicatorInfo == null) {
            return false;
        }
        int index = pipelineIndicatorInfo.getIndex();
        CMTimeRange cMTimeRange = pipelineIndicatorInfo.timeRange;
        encoderWriter.prepareParallelSegmentInfo(index, cMTimeRange, cMTimeRange);
        return true;
    }

    @Override // com.tencent.tav.core.IContextCreate
    public RenderContext renderContext() {
        EncoderWriter encoderWriter;
        if (this.renderContext == null && (encoderWriter = this.encoderWriter) != null) {
            this.rendSurface = encoderWriter.createInputSurface();
            RenderContext renderContext = new RenderContext(this.encoderWriter.getOutWidth(), this.encoderWriter.getOutHeight(), this.rendSurface);
            this.renderContext = renderContext;
            renderContext.setParams(this.renderContextParams);
        }
        return this.renderContext;
    }

    public void reset() {
        try {
            this.encoderWriter.reset();
            this.renderContext = null;
        } catch (IOException unused) {
        }
    }

    public void setDirectoryForTemporaryFiles(String str) {
        this.directoryForTemporaryFiles = str;
    }

    public void setEncodeOption(ExportConfig exportConfig) {
        this.encodeOption = exportConfig;
    }

    public void setMetadata(List<MetadataItem> list) {
        this.metadata = list;
    }

    public void setRenderContextParams(RenderContextParams renderContextParams) {
        this.renderContextParams = renderContextParams;
        RenderContext renderContext = this.renderContext;
        if (renderContext != null) {
            renderContext.setParams(renderContextParams);
        }
    }

    public void setShouldOptimizeForNetworkUse(boolean z16) {
        this.shouldOptimizeForNetworkUse = z16;
    }

    public void startSessionAtSourceTime(CMTime cMTime) {
        this.startTime = cMTime;
    }

    public boolean startWriting(IEncoderFactory iEncoderFactory) {
        if (this.videoOutputPath == null) {
            return false;
        }
        cancelWriting();
        try {
            EncoderWriter encoderWriter = new EncoderWriter(this.videoOutputPath, iEncoderFactory);
            this.encoderWriter = encoderWriter;
            encoderWriter.setEncodeOption(this.encodeOption);
            Iterator<AssetWriterInput> it = this.inputs.iterator();
            while (it.hasNext()) {
                it.next().initConfig(this);
            }
            return true;
        } catch (Exception e16) {
            Logger.e(TAG, "startWriting", e16);
            this.inputStatusHashMap.clear();
            EncoderWriter encoderWriter2 = this.encoderWriter;
            if (encoderWriter2 != null) {
                encoderWriter2.stop();
                this.encoderWriter = null;
            }
            return false;
        }
    }

    @Override // com.tencent.tav.core.AssetWriterInput.StatusListener
    public void statusChanged(AssetWriterInput assetWriterInput, AssetWriterStatus assetWriterStatus) {
        this.inputStatusHashMap.put(assetWriterInput, assetWriterStatus);
        AssetWriterStatus assetWriterStatus2 = this.status;
        updateAssetStatus();
        AssetWriterStatus assetWriterStatus3 = this.status;
        if (assetWriterStatus2 == assetWriterStatus3 || assetWriterStatus3 != AssetWriterStatus.AssetWriterStatusWriting) {
            return;
        }
        for (AssetWriterInput assetWriterInput2 : this.inputs) {
        }
    }

    public boolean finishWriting(boolean z16) {
        EncoderWriter encoderWriter = this.encoderWriter;
        boolean zStop = encoderWriter != null ? encoderWriter.stop(z16) : false;
        this.status = AssetWriterStatus.AssetWriterStatusCompleted;
        RenderContext renderContext = this.renderContext;
        if (renderContext != null) {
            renderContext.release();
            this.renderContext = null;
        }
        Surface surface = this.rendSurface;
        if (surface != null) {
            surface.release();
            this.rendSurface = null;
        }
        return zStop;
    }

    public boolean startWriting() {
        Iterator<AssetWriterInput> it = this.inputs.iterator();
        while (it.hasNext()) {
            it.next().initConfig(this);
        }
        return true;
    }
}
