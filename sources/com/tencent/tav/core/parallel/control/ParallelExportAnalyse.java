package com.tencent.tav.core.parallel.control;

import com.tencent.tav.core.parallel.info.PipelineWorkInfo;
import com.tencent.tav.coremedia.CMPerformance;
import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.decoder.logger.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0002\u0019\u001aB\u000f\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0016\u0010\u0017\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/tav/core/parallel/control/ParallelExportAnalyse;", "", "Lcom/tencent/tav/coremedia/CMPerformance;", "performanceData", "Loh5/f0;", "analyseSingleStage", "", "analyseToString", "Lcom/tencent/tav/coremedia/CMSampleBuffer;", "sample", "analyseGetSampleBuffer", "analyseAppendSampleBuffer", "Lcom/tencent/tav/core/parallel/info/PipelineWorkInfo;", "info", "Lcom/tencent/tav/core/parallel/info/PipelineWorkInfo;", "getInfo", "()Lcom/tencent/tav/core/parallel/info/PipelineWorkInfo;", "setInfo", "(Lcom/tencent/tav/core/parallel/info/PipelineWorkInfo;)V", "Ljava/util/ArrayList;", "Lcom/tencent/tav/core/parallel/control/ParallelExportAnalyse$StageAnalyse;", "Lkotlin/collections/ArrayList;", "stageAnalysis", "Ljava/util/ArrayList;", "<init>", "Companion", "StageAnalyse", "tav-foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ParallelExportAnalyse {
    private static final String TAG = "MicroMsg.ParallelExportAnalyse";
    private PipelineWorkInfo info;
    private final ArrayList<StageAnalyse> stageAnalysis;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/tav/core/parallel/control/ParallelExportAnalyse$StageAnalyse;", "", "stage", "Lcom/tencent/tav/coremedia/CMPerformance$CMPerformanceStage;", "count", "", "totalCostMs", "", "(Lcom/tencent/tav/coremedia/CMPerformance$CMPerformanceStage;IJ)V", "getCount", "()I", "setCount", "(I)V", "getStage", "()Lcom/tencent/tav/coremedia/CMPerformance$CMPerformanceStage;", "setStage", "(Lcom/tencent/tav/coremedia/CMPerformance$CMPerformanceStage;)V", "getTotalCostMs", "()J", "setTotalCostMs", "(J)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "tav-foundation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class StageAnalyse {
        private int count;
        private CMPerformance.CMPerformanceStage stage;
        private long totalCostMs;

        public StageAnalyse(CMPerformance.CMPerformanceStage stage, int i16, long j16) {
            o.g(stage, "stage");
            this.stage = stage;
            this.count = i16;
            this.totalCostMs = j16;
        }

        public static /* synthetic */ StageAnalyse copy$default(StageAnalyse stageAnalyse, CMPerformance.CMPerformanceStage cMPerformanceStage, int i16, long j16, int i17, Object obj) {
            if ((i17 & 1) != 0) {
                cMPerformanceStage = stageAnalyse.stage;
            }
            if ((i17 & 2) != 0) {
                i16 = stageAnalyse.count;
            }
            if ((i17 & 4) != 0) {
                j16 = stageAnalyse.totalCostMs;
            }
            return stageAnalyse.copy(cMPerformanceStage, i16, j16);
        }

        /* renamed from: component1, reason: from getter */
        public final CMPerformance.CMPerformanceStage getStage() {
            return this.stage;
        }

        /* renamed from: component2, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* renamed from: component3, reason: from getter */
        public final long getTotalCostMs() {
            return this.totalCostMs;
        }

        public final StageAnalyse copy(CMPerformance.CMPerformanceStage stage, int count, long totalCostMs) {
            o.g(stage, "stage");
            return new StageAnalyse(stage, count, totalCostMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StageAnalyse)) {
                return false;
            }
            StageAnalyse stageAnalyse = (StageAnalyse) other;
            return this.stage == stageAnalyse.stage && this.count == stageAnalyse.count && this.totalCostMs == stageAnalyse.totalCostMs;
        }

        public final int getCount() {
            return this.count;
        }

        public final CMPerformance.CMPerformanceStage getStage() {
            return this.stage;
        }

        public final long getTotalCostMs() {
            return this.totalCostMs;
        }

        public int hashCode() {
            return (((this.stage.hashCode() * 31) + Integer.hashCode(this.count)) * 31) + Long.hashCode(this.totalCostMs);
        }

        public final void setCount(int i16) {
            this.count = i16;
        }

        public final void setStage(CMPerformance.CMPerformanceStage cMPerformanceStage) {
            o.g(cMPerformanceStage, "<set-?>");
            this.stage = cMPerformanceStage;
        }

        public final void setTotalCostMs(long j16) {
            this.totalCostMs = j16;
        }

        public String toString() {
            return "StageAnalyse(stage=" + this.stage + ", count=" + this.count + ", totalCostMs=" + this.totalCostMs + ')';
        }
    }

    public ParallelExportAnalyse(PipelineWorkInfo info) {
        o.g(info, "info");
        this.info = info;
        this.stageAnalysis = new ArrayList<>();
    }

    private final void analyseSingleStage(CMPerformance cMPerformance) {
        Object next;
        Iterator<T> it = this.stageAnalysis.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((StageAnalyse) next).getStage() == cMPerformance.stage) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        StageAnalyse stageAnalyse = (StageAnalyse) next;
        if (stageAnalyse == null) {
            CMPerformance.CMPerformanceStage stage = cMPerformance.stage;
            o.f(stage, "stage");
            this.stageAnalysis.add(new StageAnalyse(stage, 1, cMPerformance.costMs()));
        } else {
            stageAnalyse.setCount(stageAnalyse.getCount() + 1);
            stageAnalyse.setTotalCostMs(stageAnalyse.getTotalCostMs() + cMPerformance.costMs());
        }
        ArrayList<CMPerformance> preNodes = cMPerformance.preNodes;
        o.f(preNodes, "preNodes");
        for (CMPerformance cMPerformance2 : preNodes) {
            o.d(cMPerformance2);
            analyseSingleStage(cMPerformance2);
        }
    }

    private final String analyseToString() {
        StringBuffer stringBuffer = new StringBuffer("\n");
        for (StageAnalyse stageAnalyse : this.stageAnalysis) {
            stringBuffer.append("[" + stageAnalyse.getStage() + ':' + (stageAnalyse.getTotalCostMs() / stageAnalyse.getCount()) + "]\n");
        }
        String string = stringBuffer.toString();
        o.f(string, "toString(...)");
        return string;
    }

    public final void analyseAppendSampleBuffer(CMSampleBuffer sample) {
        o.g(sample, "sample");
        CMPerformance cMPerformance = sample.getState().performance;
        o.d(cMPerformance);
        analyseSingleStage(cMPerformance);
        Logger.d(TAG, "[" + this.info.getIndicator().getIndex() + "]analyse output buffer: " + analyseToString());
    }

    public final void analyseGetSampleBuffer(CMSampleBuffer sample) {
        Object next;
        o.g(sample, "sample");
        CMPerformance cMPerformance = sample.getState().performance;
        o.d(cMPerformance);
        analyseSingleStage(cMPerformance);
        Iterator<T> it = this.stageAnalysis.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            StageAnalyse stageAnalyse = (StageAnalyse) next;
            if (stageAnalyse.getStage() == CMPerformance.CMPerformanceStage.RENDER && stageAnalyse.getCount() % 30 == 0) {
                break;
            }
        }
        if (((StageAnalyse) next) != null) {
            Logger.d(TAG, "[" + this.info.getIndicator().getIndex() + "]analyse input buffer: " + analyseToString());
        }
    }

    public final PipelineWorkInfo getInfo() {
        return this.info;
    }

    public final void setInfo(PipelineWorkInfo pipelineWorkInfo) {
        o.g(pipelineWorkInfo, "<set-?>");
        this.info = pipelineWorkInfo;
    }
}
