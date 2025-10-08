package com.tencent.tav.core.parallel;

import com.tencent.tav.asset.AssetTrack;
import com.tencent.tav.asset.CompositionTrackSegment;
import com.tencent.tav.core.AssetParallelExportSession;
import com.tencent.tav.core.parallel.info.PipelineIndicatorInfo;
import com.tencent.tav.decoder.CodecHelper;
import com.tencent.tav.decoder.DecoderUtils;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.extractor.AssetExtractor;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0011\u0010\u000fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\"\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0003\u0010\u0010\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/tav/core/parallel/FixedParallelStrategy;", "Lcom/tencent/tav/core/parallel/BaseParallelStrategy;", "", "parallelSize", "Lcom/tencent/tav/core/AssetParallelExportSession;", "exportSession", "Ljava/util/ArrayList;", "Lcom/tencent/tav/core/parallel/info/PipelineIndicatorInfo;", "list", "Loh5/f0;", "calculateSubsection", "Lcom/tencent/tav/core/AssetParallelExportSession;", "getExportSession", "()Lcom/tencent/tav/core/AssetParallelExportSession;", "setExportSession", "(Lcom/tencent/tav/core/AssetParallelExportSession;)V", "I", "<init>", "Companion", "tav-foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FixedParallelStrategy extends BaseParallelStrategy {
    private static final String TAG = "MicroMsg.FixedParallelStrategy";
    private AssetParallelExportSession exportSession;
    private int parallelSize;

    public FixedParallelStrategy(AssetParallelExportSession exportSession) {
        o.g(exportSession, "exportSession");
        this.exportSession = exportSession;
        this.parallelSize = 5;
        int i16 = CodecHelper.HARD_CODE_PARALLEL_COUNT;
        if (i16 > 0) {
            this.parallelSize = i16;
            Logger.i(TAG, "CodecHelper set debug suggestParallelCount:" + this.parallelSize);
            return;
        }
        if (exportSession.getExportConfig().getSuggestParallelCount() > 0) {
            this.parallelSize = this.exportSession.getExportConfig().getSuggestParallelCount();
            Logger.i(TAG, "exportSession set suggestParallelCount:" + this.parallelSize);
        }
    }

    @Override // com.tencent.tav.core.parallel.IParallelStrategy
    public void calculateSubsection(AssetParallelExportSession assetParallelExportSession, ArrayList<PipelineIndicatorInfo> arrayList) {
        o.d(assetParallelExportSession);
        int durationUs = (int) (assetParallelExportSession.getTimeRange().getDurationUs() / 10000000);
        int i16 = this.parallelSize;
        if (durationUs > i16) {
            durationUs = i16;
        }
        this.parallelSize = durationUs;
        long startUs = assetParallelExportSession.timeRange.getStartUs();
        if (this.parallelSize <= 1) {
            long j16 = 1000;
            addPipelineIndicator(0, startUs / j16, assetParallelExportSession.timeRange.getEndUs() / j16, arrayList);
            Logger.i(TAG, "parallel size is 1");
            return;
        }
        long durationUs2 = assetParallelExportSession.getTimeRange().getDurationUs() / this.parallelSize;
        Logger.i(TAG, "calculateSubsection offset:%d currentPts:%d", Long.valueOf(durationUs2), Long.valueOf(startUs));
        int i17 = 0;
        if (this.parallelSize == 1) {
            long j17 = 1000;
            addPipelineIndicator(0, startUs / j17, assetParallelExportSession.timeRange.getEndUs() / j17, arrayList);
        } else {
            AssetExtractor assetExtractor = new AssetExtractor();
            Object obj = assetParallelExportSession.asset.getTracks().get(0);
            o.e(obj, "null cannot be cast to non-null type com.tencent.tav.asset.AssetTrack<*>");
            Object obj2 = ((AssetTrack) obj).getSegments().get(0);
            o.e(obj2, "null cannot be cast to non-null type com.tencent.tav.asset.CompositionTrackSegment");
            assetExtractor.setDataSource(((CompositionTrackSegment) obj2).getSourcePath());
            assetExtractor.selectTrack(DecoderUtils.getFirstTrackIndex(assetExtractor, "video/"));
            long durationUs3 = durationUs2;
            while (true) {
                long j18 = startUs + durationUs3;
                if (j18 >= assetParallelExportSession.getTimeRange().getEndUs() || i17 >= this.parallelSize - 1) {
                    break;
                }
                assetExtractor.seekTo(j18, 1);
                long sampleTime = assetExtractor.getSampleTime();
                Logger.i(TAG, "currentPts:%d sampleTime:%d", Long.valueOf(startUs), Long.valueOf(sampleTime));
                if (sampleTime <= 0 && startUs == 0) {
                    int i18 = this.parallelSize;
                    if (i18 <= 1) {
                        break;
                    }
                    this.parallelSize = i18 - 1;
                    durationUs3 = assetParallelExportSession.getTimeRange().getDurationUs() / this.parallelSize;
                    Logger.i(TAG, "update parallel size:" + this.parallelSize + " offset:" + durationUs3);
                } else {
                    if (sampleTime <= startUs) {
                        break;
                    }
                    long j19 = 1000;
                    addPipelineIndicator(i17, startUs / j19, sampleTime / j19, arrayList);
                    startUs = sampleTime;
                    i17++;
                }
            }
            if (startUs < assetParallelExportSession.timeRange.getEndUs()) {
                long j26 = 1000;
                Logger.i(TAG, "add last currentPts:%d sampleTime:%d", Long.valueOf(startUs), Long.valueOf(assetParallelExportSession.timeRange.getEndUs()));
                addPipelineIndicator(i17, startUs / j26, assetParallelExportSession.timeRange.getEndUs() / j26, arrayList);
            }
            assetExtractor.release();
        }
        o.d(arrayList);
        int size = arrayList.size();
        this.parallelSize = size;
        Logger.i(TAG, "calculateSubsection final parallelSize:%d", Integer.valueOf(size));
    }

    public final AssetParallelExportSession getExportSession() {
        return this.exportSession;
    }

    @Override // com.tencent.tav.core.parallel.IParallelStrategy
    /* renamed from: parallelSize, reason: from getter */
    public int getParallelSize() {
        return this.parallelSize;
    }

    public final void setExportSession(AssetParallelExportSession assetParallelExportSession) {
        o.g(assetParallelExportSession, "<set-?>");
        this.exportSession = assetParallelExportSession;
    }
}
