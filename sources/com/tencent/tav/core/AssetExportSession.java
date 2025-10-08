package com.tencent.tav.core;

import com.tencent.tav.asset.Asset;
import com.tencent.tav.asset.MetadataItem;
import com.tencent.tav.codec.DefaultMediaFactory;
import com.tencent.tav.codec.IMediaFactory;
import com.tencent.tav.core.compositing.VideoCompositing;
import com.tencent.tav.core.composition.VideoComposition;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.EncoderWriter;
import com.tencent.tav.decoder.IEncoderFactory;
import com.tencent.tav.decoder.RenderContextParams;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.report.ExportReportSession;
import java.util.List;

/* loaded from: classes13.dex */
public class AssetExportSession {
    public static final String TAG = "AssetExportSession";
    boolean appliesPreferredTrackTransform;
    Asset asset;
    AssetExtension assetExtension;
    private AudioMix audioMix;
    boolean calculateBfsTransform;
    private final ExportConfig exportConfig;
    ExportErrorStatus exportErrorStatus;
    private AssetExportThread exportThread;
    private boolean isEnableNewTextureBlitting;
    private boolean isEnableOptimizedVideoFrameSampling;
    private boolean isNeedCheckFrameProcessTimeout;
    private IMediaFactory mediaFactory;
    private List<MetadataItem> metadata;
    String outputFilePath;
    String outputFileType;
    private String presetName;
    public ExportErrorStatus processErrorStatus;
    float progress;
    private RenderContextParams renderContextParams;
    private boolean revertMode;
    AssetExportSessionStatus status;
    private List<String> supportedFileTypes;
    CMTimeRange timeRange;
    private boolean timeoutInterruptWork;
    VideoCompositing videoCompositing;
    VideoComposition videoComposition;

    public enum AssetExportSessionStatus {
        AssetExportSessionStatusUnknown,
        AssetExportSessionStatusExporting,
        AssetExportSessionStatusCompleted,
        AssetExportSessionStatusFailed,
        AssetExportSessionStatusCancelled,
        AssetExportSessionStatusTimeout
    }

    public interface ExportCallbackHandler {
        void handlerCallback(AssetExportSession assetExportSession);
    }

    @Deprecated
    public AssetExportSession(Asset asset, EncoderWriter.OutputConfig outputConfig) {
        this(asset, new ExportConfig(outputConfig), new AssetExtension(AssetExtension.SCENE_EXPORT));
    }

    public void cancelExport() {
        Logger.i("AssetExportSession", "cancelExport");
        AssetExportThread assetExportThread = this.exportThread;
        if (assetExportThread != null) {
            assetExportThread.cancel();
        }
    }

    public void exportAsynchronouslyWithCompletionHandler(ExportCallbackHandler exportCallbackHandler) {
        AssetExportThread assetExportThread = new AssetExportThread(this, exportCallbackHandler, this.audioMix, this.exportConfig);
        this.exportThread = assetExportThread;
        assetExportThread.setRenderContextParams(this.renderContextParams);
        this.exportThread.setMediaFactory(this.mediaFactory);
        this.exportThread.setTimeoutParameter(this.isNeedCheckFrameProcessTimeout, this.timeoutInterruptWork);
        this.exportThread.startExport();
    }

    public Asset getAsset() {
        return this.asset;
    }

    public AudioMix getAudioMix() {
        return this.audioMix;
    }

    public int getErrCode() {
        ExportErrorStatus exportErrorStatus = this.exportErrorStatus;
        if (exportErrorStatus != null) {
            return exportErrorStatus.code;
        }
        return 0;
    }

    public ExportConfig getExportConfig() {
        return this.exportConfig;
    }

    public ExportErrorStatus getExportErrorStatus() {
        return this.exportErrorStatus;
    }

    public List<MetadataItem> getMetadata() {
        return this.metadata;
    }

    public String getOutputFilePath() {
        return this.outputFilePath;
    }

    public String getOutputFileType() {
        return this.outputFileType;
    }

    public String getPresetName() {
        return this.presetName;
    }

    public float getProgress() {
        return this.progress;
    }

    public RenderContextParams getRenderContextParams() {
        return this.renderContextParams;
    }

    public ExportReportSession getReportSession() {
        AssetExportThread assetExportThread = this.exportThread;
        if (assetExportThread != null) {
            return assetExportThread.getReportSession();
        }
        return null;
    }

    public AssetExportSessionStatus getStatus() {
        return this.status;
    }

    public List<String> getSupportedFileTypes() {
        return this.supportedFileTypes;
    }

    public Throwable getThrowable() {
        ExportErrorStatus exportErrorStatus = this.exportErrorStatus;
        if (exportErrorStatus != null) {
            return exportErrorStatus.throwable;
        }
        return null;
    }

    public CMTimeRange getTimeRange() {
        return this.timeRange;
    }

    public VideoComposition getVideoComposition() {
        return this.videoComposition;
    }

    public boolean isEnableNewTextureBlitting() {
        return this.isEnableNewTextureBlitting;
    }

    public boolean isEnableOptimizedVideoFrameSampling() {
        return this.isEnableOptimizedVideoFrameSampling;
    }

    public boolean isRevertMode() {
        return this.revertMode;
    }

    public void release() {
        AudioMix audioMix = this.audioMix;
        if (audioMix != null) {
            audioMix.release();
            this.audioMix = null;
        }
    }

    public void setAppliesPreferredTrackTransform(boolean z16) {
        this.appliesPreferredTrackTransform = z16;
    }

    public void setAudioMix(AudioMix audioMix) {
        this.audioMix = audioMix;
    }

    public void setCalculateBfsTransform(boolean z16) {
        this.calculateBfsTransform = z16;
    }

    public void setEnableNewTextureBlitting(boolean z16) {
        this.isEnableNewTextureBlitting = z16;
    }

    public void setEnableOptimizedVideoFrameSampling(boolean z16) {
        this.isEnableOptimizedVideoFrameSampling = z16;
    }

    @Deprecated
    public void setEncoderFactory(IEncoderFactory iEncoderFactory) {
        this.mediaFactory = new DefaultMediaFactory(iEncoderFactory, null);
    }

    public void setMediaFactory(IMediaFactory iMediaFactory) {
        this.mediaFactory = iMediaFactory;
    }

    public void setMetadata(List<MetadataItem> list) {
        this.metadata = list;
    }

    public void setOutputFilePath(String str) {
        this.outputFilePath = str;
    }

    public void setOutputFileType(String str) {
        this.outputFileType = str;
    }

    public void setRenderContextParams(RenderContextParams renderContextParams) {
        this.renderContextParams = renderContextParams;
        AssetExportThread assetExportThread = this.exportThread;
        if (assetExportThread != null) {
            assetExportThread.setRenderContextParams(renderContextParams);
        }
    }

    public void setRevertMode(boolean z16) {
        this.revertMode = z16;
    }

    public void setTimeRange(CMTimeRange cMTimeRange) {
        this.timeRange = cMTimeRange;
    }

    public void setTimeoutParameter(boolean z16, boolean z17) {
        this.isNeedCheckFrameProcessTimeout = z16;
        this.timeoutInterruptWork = z17;
    }

    public void setVideoComposition(VideoComposition videoComposition) {
        this.videoComposition = videoComposition;
        if (videoComposition != null) {
            this.videoCompositing = videoComposition.getCustomVideoCompositor();
        }
    }

    public AssetExportSession(Asset asset, ExportConfig exportConfig) {
        this(asset, exportConfig, new AssetExtension(AssetExtension.SCENE_EXPORT));
    }

    public AssetExportSession(Asset asset, ExportConfig exportConfig, AssetExtension assetExtension) {
        this.outputFileType = "mp4";
        this.revertMode = false;
        this.isEnableOptimizedVideoFrameSampling = false;
        this.isEnableNewTextureBlitting = false;
        this.isNeedCheckFrameProcessTimeout = true;
        this.timeoutInterruptWork = false;
        this.appliesPreferredTrackTransform = false;
        this.calculateBfsTransform = false;
        this.asset = asset;
        this.assetExtension = assetExtension;
        if (exportConfig == null || !exportConfig.available()) {
            Logger.e("AssetExportSession", "AssetExportSession: encodeOption \u4e0d\u5408\u6cd5");
            exportConfig = new ExportConfig((int) asset.getNaturalSize().width, (int) asset.getNaturalSize().height);
        }
        this.exportConfig = exportConfig;
    }
}
