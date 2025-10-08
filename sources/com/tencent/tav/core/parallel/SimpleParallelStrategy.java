package com.tencent.tav.core.parallel;

import android.media.MediaFormat;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.tav.asset.AssetTrack;
import com.tencent.tav.asset.CompositionTrackSegment;
import com.tencent.tav.core.AssetParallelExportSession;
import com.tencent.tav.core.parallel.info.PipelineIndicatorInfo;
import com.tencent.tav.decoder.CodecHelper;
import com.tencent.tav.decoder.DecoderUtils;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.extractor.AssetExtractor;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class SimpleParallelStrategy extends BaseParallelStrategy {
    AssetExtractor extractor = new AssetExtractor();
    private int parallelSize;

    public SimpleParallelStrategy(AssetParallelExportSession assetParallelExportSession) {
        this.parallelSize = 1;
        this.extractor.setDataSource(((CompositionTrackSegment) ((AssetTrack) assetParallelExportSession.asset.getTracks().get(0)).getSegments().get(0)).getSourcePath());
        int firstTrackIndex = DecoderUtils.getFirstTrackIndex(this.extractor, "video/");
        this.extractor.selectTrack(firstTrackIndex);
        MediaFormat trackFormat = this.extractor.getTrackFormat(firstTrackIndex);
        try {
            int supportMaxParallelCount = CodecHelper.getSupportMaxParallelCount(trackFormat.containsKey("width") ? trackFormat.getInteger("width") : 0, trackFormat.containsKey("height") ? trackFormat.getInteger("height") : 0, trackFormat.containsKey("frame-rate") ? trackFormat.getInteger("frame-rate") : 30, trackFormat.containsKey(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE) ? trackFormat.getInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE) : 0L, trackFormat.getString("mime"));
            this.parallelSize = supportMaxParallelCount;
            Logger.i("SimpleParallelStrategy", "parallelSize %d", Integer.valueOf(supportMaxParallelCount));
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.tav.core.parallel.IParallelStrategy
    public void calculateSubsection(AssetParallelExportSession assetParallelExportSession, ArrayList<PipelineIndicatorInfo> arrayList) {
        long durationUs = assetParallelExportSession.getTimeRange().getDurationUs() / this.parallelSize;
        long startUs = assetParallelExportSession.timeRange.getStartUs();
        if (this.parallelSize == 1) {
            addPipelineIndicator(0, startUs / 1000, assetParallelExportSession.timeRange.getEndUs() / 1000, arrayList);
        } else {
            long j16 = startUs;
            int i16 = 0;
            while (true) {
                long j17 = j16 + durationUs;
                if (j17 >= assetParallelExportSession.getTimeRange().getEndUs() || i16 >= this.parallelSize - 1) {
                    break;
                }
                this.extractor.seekTo(j17, 1);
                long sampleTime = this.extractor.getSampleTime();
                int i17 = i16 + 1;
                addPipelineIndicator(i16, j16 / 1000, sampleTime / 1000, arrayList);
                if (sampleTime <= j16) {
                    i16 = i17;
                    break;
                } else {
                    j16 = sampleTime;
                    i16 = i17;
                }
            }
            if (j16 < assetParallelExportSession.timeRange.getEndUs()) {
                addPipelineIndicator(i16, j16 / 1000, assetParallelExportSession.timeRange.getEndUs() / 1000, arrayList);
            }
            this.extractor.release();
        }
        int size = arrayList.size();
        this.parallelSize = size;
        Logger.i("SimpleParallelStrategy", "calculateSubsection final parallelSize:%d", Integer.valueOf(size));
    }

    @Override // com.tencent.tav.core.parallel.IParallelStrategy
    public int parallelSize() {
        return this.parallelSize;
    }
}
