package com.tencent.tav.core.parallel.control;

import android.os.HandlerThread;
import com.tencent.tav.core.AssetParallelSegmentStatus;
import com.tencent.tav.core.parallel.info.PipelineIndicatorInfo;
import com.tencent.tav.core.parallel.info.PipelineWorkInfo;
import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.decoder.logger.Logger;
import di5.l;
import di5.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000f\u0018\u0000 <2\u00020\u0001:\u0001<B\u0007\u00a2\u0006\u0004\b:\u0010;J \u0010\u0007\u001a\u00020\u00062\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J \u0010\f\u001a\u00020\u00062\u0016\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0002J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002J \u0010\u0010\u001a\u00020\u00062\u0016\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002JB\u0010\u0015\u001a\u00020\u00062\u0016\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\"\u0010\u0014\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013J\u0016\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0016J\u0016\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0016J\u001e\u0010\u001a\u001a\u00020\u00062\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004J\u0006\u0010\u001b\u001a\u00020\u0006J\u0016\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u001d\u001a\u00020\bJ\u0006\u0010\u001e\u001a\u00020\u0011J\u0006\u0010\u001f\u001a\u00020\u0011J\u0006\u0010 \u001a\u00020\u0011J\u0010\u0010\"\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010!R\u0016\u0010#\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b#\u0010$R0\u0010(\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020&0%j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020&`'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b(\u0010)R*\u0010*\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b*\u0010+R&\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u000b\u0010,R2\u0010\u0014\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0014\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020\b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020\b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b3\u00102R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\t\u00102R\u0016\u00104\u001a\u00020.8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b4\u00100R\"\u00105\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b5\u00102\u001a\u0004\b6\u00107\"\u0004\b8\u00109\u00a8\u0006="}, d2 = {"Lcom/tencent/tav/core/parallel/control/ParallelExportController;", "", "Ljava/util/ArrayList;", "Lcom/tencent/tav/core/parallel/info/PipelineWorkInfo;", "Lkotlin/collections/ArrayList;", "info", "Loh5/f0;", "setupWorkInfo", "", "currentFrameRate", "Lkotlin/Function1;", "startWork", "reuseWork", "Ljava/lang/Runnable;", "callback", "releaseWorkResource", "createNewWork", "", "hasPreparedWork", "Lkotlin/Function3;", "releaseWork", "registerFunction", "Lcom/tencent/tav/coremedia/CMSampleBuffer;", "buffer", "analyseGetSampleBuffer", "analyseAppendSampleBuffer", "startExport", "tryStartOneMoreWork", "handleWorkFinish", "currentRunSize", "canWorkReuse", "allWorkFinish", "allSuccess", "Lcom/tencent/tav/core/parallel/info/PipelineIndicatorInfo;", "markHardwareLimit", "hardwareLimit", "Z", "Ljava/util/HashMap;", "Lcom/tencent/tav/core/parallel/control/ParallelExportAnalyse;", "Lkotlin/collections/HashMap;", "performanceMap", "Ljava/util/HashMap;", "exportWork", "Ljava/util/ArrayList;", "Ldi5/l;", "Ldi5/q;", "", "startTimeMs", "J", "totalFrame", "I", "lastFrameRate", "lastTimestampMs", "maxParallelCount", "getMaxParallelCount", "()I", "setMaxParallelCount", "(I)V", "<init>", "()V", "Companion", "tav-foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ParallelExportController {
    private static final int DEFAULT_FRAME = 20;
    private static final int FRAME_BUFF = 10;
    private static final int MAX_WORK_COUNT = 5;
    private static final String TAG = "ParallelExportController";
    private static final int TIME_INTERVAL = 3000;
    private ArrayList<PipelineWorkInfo> exportWork;
    private boolean hardwareLimit;
    private long lastTimestampMs;
    private int maxParallelCount;
    private q releaseWork;
    private long startTimeMs;
    private l startWork;
    private final HashMap<PipelineWorkInfo, ParallelExportAnalyse> performanceMap = new HashMap<>();
    private int totalFrame = 30;
    private int lastFrameRate = 20;
    private int currentFrameRate = 20;

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void createNewWork(di5.l r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L5e
            java.util.ArrayList<com.tencent.tav.core.parallel.info.PipelineWorkInfo> r0 = r6.exportWork
            r1 = 0
            if (r0 == 0) goto L36
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L32
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.tencent.tav.core.parallel.info.PipelineWorkInfo r3 = (com.tencent.tav.core.parallel.info.PipelineWorkInfo) r3
            com.tencent.tav.core.parallel.info.PipelineIndicatorInfo r4 = r3.getIndicator()
            com.tencent.tav.core.AssetParallelSegmentStatus r4 = r4.getSegmentStatus()
            com.tencent.tav.core.AssetParallelSegmentStatus r5 = com.tencent.tav.core.AssetParallelSegmentStatus.AssetParallelStatusPrepared
            if (r4 != r5) goto L2e
            com.tencent.tav.core.parallel.info.PipelineIndicatorInfo r3 = r3.getIndicator()
            int r3 = r3.type
            r4 = 1
            if (r3 != r4) goto L2e
            goto L2f
        L2e:
            r4 = 0
        L2f:
            if (r4 == 0) goto Lb
            goto L33
        L32:
            r2 = r1
        L33:
            com.tencent.tav.core.parallel.info.PipelineWorkInfo r2 = (com.tencent.tav.core.parallel.info.PipelineWorkInfo) r2
            goto L37
        L36:
            r2 = r1
        L37:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "tryStartOneMoreWork index:"
            r0.<init>(r3)
            if (r2 == 0) goto L4f
            com.tencent.tav.core.parallel.info.PipelineIndicatorInfo r3 = r2.getIndicator()
            if (r3 == 0) goto L4f
            int r1 = r3.getIndex()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L4f:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ParallelExportController"
            com.tencent.tav.decoder.logger.Logger.i(r1, r0)
            r7.invoke(r2)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tav.core.parallel.control.ParallelExportController.createNewWork(di5.l):void");
    }

    private final int currentFrameRate() {
        return (this.currentFrameRate * 1000) / 3000;
    }

    private final boolean hasPreparedWork() {
        ArrayList<PipelineWorkInfo> arrayList = this.exportWork;
        Object obj = null;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                PipelineWorkInfo pipelineWorkInfo = (PipelineWorkInfo) next;
                if (pipelineWorkInfo.getIndicator().getSegmentStatus() == AssetParallelSegmentStatus.AssetParallelStatusPrepared && pipelineWorkInfo.getIndicator().type == 1) {
                    obj = next;
                    break;
                }
            }
            obj = (PipelineWorkInfo) obj;
        }
        return obj != null;
    }

    private final void releaseWorkResource(Runnable runnable) {
        Object next;
        ArrayList<PipelineWorkInfo> arrayList = this.exportWork;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                PipelineWorkInfo pipelineWorkInfo = (PipelineWorkInfo) next;
                boolean z16 = false;
                if (pipelineWorkInfo.getIndicator().getSegmentStatus() == AssetParallelSegmentStatus.AssetReaderStatusWriteFinish && pipelineWorkInfo.getIndicator().type == 1) {
                    HandlerThread handlerThread = pipelineWorkInfo.thread;
                    if (handlerThread != null && handlerThread.isAlive()) {
                        z16 = true;
                    }
                }
                if (z16) {
                    break;
                }
            }
            PipelineWorkInfo pipelineWorkInfo2 = (PipelineWorkInfo) next;
            if (pipelineWorkInfo2 != null) {
                q qVar = this.releaseWork;
                if (qVar != null) {
                    qVar.invoke(pipelineWorkInfo2, runnable, Boolean.FALSE);
                    return;
                }
                return;
            }
        }
        runnable.run();
    }

    private final void reuseWork(l lVar) {
        Object obj;
        Object next;
        ArrayList<PipelineWorkInfo> arrayList;
        ArrayList<PipelineWorkInfo> arrayList2 = this.exportWork;
        if (arrayList2 != null) {
            Iterator<T> it = arrayList2.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                PipelineWorkInfo pipelineWorkInfo = (PipelineWorkInfo) next;
                if (pipelineWorkInfo.getIndicator().getSegmentStatus() == AssetParallelSegmentStatus.AssetReaderStatusWriteFinish && pipelineWorkInfo.getIndicator().type == 1) {
                    break;
                }
            }
            PipelineWorkInfo pipelineWorkInfo2 = (PipelineWorkInfo) next;
            if (pipelineWorkInfo2 == null || (arrayList = this.exportWork) == null) {
                return;
            }
            Iterator<T> it5 = arrayList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next2 = it5.next();
                PipelineWorkInfo pipelineWorkInfo3 = (PipelineWorkInfo) next2;
                if (pipelineWorkInfo3.getIndicator().getSegmentStatus() == AssetParallelSegmentStatus.AssetParallelStatusPrepared && pipelineWorkInfo3.getIndicator().type == 1) {
                    obj = next2;
                    break;
                }
            }
            PipelineWorkInfo pipelineWorkInfo4 = (PipelineWorkInfo) obj;
            if (pipelineWorkInfo4 == null) {
                return;
            }
            Logger.i(TAG, "try reuse Work from:" + pipelineWorkInfo2.getIndicator().getIndex() + " to:" + pipelineWorkInfo4.getIndicator().getIndex());
            pipelineWorkInfo2.reuseWork(pipelineWorkInfo4);
            if (lVar != null) {
                lVar.invoke(pipelineWorkInfo2);
            }
        }
    }

    private final void setupWorkInfo(ArrayList<PipelineWorkInfo> arrayList) {
        this.exportWork = arrayList;
        Object obj = null;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((PipelineWorkInfo) next).type == 2) {
                    obj = next;
                    break;
                }
            }
            obj = (PipelineWorkInfo) obj;
        }
        int i16 = obj == null ? 0 : 1;
        Logger.i(TAG, "exportWork video count:" + (arrayList.size() - i16) + " audio count:" + i16);
        for (PipelineWorkInfo pipelineWorkInfo : arrayList) {
            this.performanceMap.put(pipelineWorkInfo, new ParallelExportAnalyse(pipelineWorkInfo));
        }
    }

    public final boolean allSuccess() {
        ArrayList<PipelineWorkInfo> arrayList = this.exportWork;
        Object obj = null;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((PipelineWorkInfo) next).getIndicator().getSegmentStatus() != AssetParallelSegmentStatus.AssetReaderStatusWriteFinish) {
                    obj = next;
                    break;
                }
            }
            obj = (PipelineWorkInfo) obj;
        }
        return obj == null;
    }

    public final boolean allWorkFinish() {
        ArrayList<PipelineWorkInfo> arrayList = this.exportWork;
        Object obj = null;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                PipelineWorkInfo pipelineWorkInfo = (PipelineWorkInfo) next;
                if ((pipelineWorkInfo.getIndicator().getSegmentStatus() == AssetParallelSegmentStatus.AssetReaderStatusWriteFinish && pipelineWorkInfo.getIndicator().getSegmentStatus() == AssetParallelSegmentStatus.AssetParallelStatusFailed) ? false : true) {
                    obj = next;
                    break;
                }
            }
            obj = (PipelineWorkInfo) obj;
        }
        return obj == null;
    }

    public final void analyseAppendSampleBuffer(PipelineWorkInfo info, CMSampleBuffer buffer) {
        o.g(info, "info");
        o.g(buffer, "buffer");
        ParallelExportAnalyse parallelExportAnalyse = this.performanceMap.get(info);
        if (parallelExportAnalyse != null) {
            parallelExportAnalyse.analyseAppendSampleBuffer(buffer);
        }
    }

    public final void analyseGetSampleBuffer(PipelineWorkInfo info, CMSampleBuffer buffer) {
        o.g(info, "info");
        o.g(buffer, "buffer");
        ParallelExportAnalyse parallelExportAnalyse = this.performanceMap.get(info);
        if (parallelExportAnalyse != null) {
            parallelExportAnalyse.analyseGetSampleBuffer(buffer);
        }
        this.totalFrame++;
        this.currentFrameRate++;
        if (System.currentTimeMillis() - this.lastTimestampMs >= 3000) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.lastTimestampMs = jCurrentTimeMillis;
            long j16 = (this.totalFrame * 1000) / (jCurrentTimeMillis - this.startTimeMs);
            if (currentFrameRate() - this.lastFrameRate >= 10 && !this.hardwareLimit) {
                tryStartOneMoreWork();
            }
            Logger.i(TAG, "current work size:" + currentRunSize() + " frameRate:" + j16 + " currentRate:" + currentFrameRate() + " lastFrameRate:" + this.lastFrameRate);
            int iCurrentFrameRate = currentFrameRate();
            int i16 = this.lastFrameRate;
            if (iCurrentFrameRate < i16) {
                iCurrentFrameRate = i16;
            }
            this.lastFrameRate = iCurrentFrameRate;
            this.currentFrameRate = 0;
        }
        int i17 = this.maxParallelCount;
        int iCurrentRunSize = currentRunSize();
        if (i17 < iCurrentRunSize) {
            i17 = iCurrentRunSize;
        }
        this.maxParallelCount = i17;
    }

    public final boolean canWorkReuse() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int currentRunSize() {
        /*
            r7 = this;
            java.util.ArrayList<com.tencent.tav.core.parallel.info.PipelineWorkInfo> r0 = r7.exportWork
            r1 = 0
            if (r0 == 0) goto L3c
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        Le:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L38
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.tencent.tav.core.parallel.info.PipelineWorkInfo r4 = (com.tencent.tav.core.parallel.info.PipelineWorkInfo) r4
            com.tencent.tav.core.parallel.info.PipelineIndicatorInfo r5 = r4.getIndicator()
            com.tencent.tav.core.AssetParallelSegmentStatus r5 = r5.getSegmentStatus()
            com.tencent.tav.core.AssetParallelSegmentStatus r6 = com.tencent.tav.core.AssetParallelSegmentStatus.AssetParallelStatusStarted
            if (r5 != r6) goto L31
            com.tencent.tav.core.parallel.info.PipelineIndicatorInfo r4 = r4.getIndicator()
            int r4 = r4.type
            r5 = 1
            if (r4 != r5) goto L31
            goto L32
        L31:
            r5 = r1
        L32:
            if (r5 == 0) goto Le
            r2.add(r3)
            goto Le
        L38:
            int r1 = r2.size()
        L3c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tav.core.parallel.control.ParallelExportController.currentRunSize():int");
    }

    public final int getMaxParallelCount() {
        return this.maxParallelCount;
    }

    public final void handleWorkFinish(PipelineWorkInfo info, Runnable callback) {
        o.g(info, "info");
        o.g(callback, "callback");
        if (!hasPreparedWork()) {
            q qVar = this.releaseWork;
            if (qVar != null) {
                qVar.invoke(info, callback, Boolean.FALSE);
                return;
            }
            return;
        }
        if (canWorkReuse()) {
            reuseWork(this.startWork);
            return;
        }
        q qVar2 = this.releaseWork;
        if (qVar2 != null) {
            qVar2.invoke(info, new Runnable() { // from class: com.tencent.tav.core.parallel.control.ParallelExportController$handleWorkFinish$1$1
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0.tryStartOneMoreWork();
                }
            }, Boolean.FALSE);
        }
    }

    public final void markHardwareLimit(PipelineIndicatorInfo pipelineIndicatorInfo) {
        Logger.i(TAG, "markHardwareLimit:" + pipelineIndicatorInfo);
        this.hardwareLimit = true;
    }

    public final void registerFunction(l lVar, q qVar) {
        this.startWork = lVar;
        this.releaseWork = qVar;
    }

    public final void setMaxParallelCount(int i16) {
        this.maxParallelCount = i16;
    }

    public final void startExport(ArrayList<PipelineWorkInfo> info) {
        o.g(info, "info");
        setupWorkInfo(info);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.lastTimestampMs = jCurrentTimeMillis;
        this.startTimeMs = jCurrentTimeMillis;
        l lVar = this.startWork;
        if (lVar != null) {
            ArrayList<PipelineWorkInfo> arrayList = this.exportWork;
            Object obj = null;
            if (arrayList != null) {
                Iterator<T> it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    PipelineWorkInfo pipelineWorkInfo = (PipelineWorkInfo) next;
                    if (pipelineWorkInfo.getIndicator().getSegmentStatus() == AssetParallelSegmentStatus.AssetParallelStatusPrepared && pipelineWorkInfo.getIndicator().type == 2) {
                        obj = next;
                        break;
                    }
                }
                obj = (PipelineWorkInfo) obj;
            }
            lVar.invoke(obj);
        }
        tryStartOneMoreWork();
    }

    public final synchronized void tryStartOneMoreWork() {
        Logger.i(TAG, "tryStartOneMoreWork currentRunSize:%d", Integer.valueOf(currentRunSize()));
        if (currentRunSize() >= 5) {
            return;
        }
        if (hasPreparedWork()) {
            createNewWork(this.startWork);
        }
    }
}
