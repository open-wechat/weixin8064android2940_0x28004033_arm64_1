package com.tencent.mm.hardcoder;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes14.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Queue f64270d = new ConcurrentLinkedQueue();

    /* renamed from: e, reason: collision with root package name */
    public Thread f64271e = null;

    /* JADX WARN: Removed duplicated region for block: B:148:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0271 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x031a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x028c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:229:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:231:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f4 A[Catch: all -> 0x0254, Exception -> 0x0259, TRY_LEAVE, TryCatch #28 {Exception -> 0x0259, all -> 0x0254, blocks: (B:92:0x01d6, B:95:0x01f4), top: B:218:0x01d6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(long r18, java.util.List r20, int r21, int r22, int r23, int[] r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 821
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.hardcoder.h.a(long, java.util.List, int, int, int, int[]):void");
    }

    public void finalize() throws Throwable {
        super.finalize();
        ((ConcurrentLinkedQueue) this.f64270d).clear();
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        n.c("Hardcoder.HCPerfStatThread", "HCPerfStatThread start to run.");
        if (Thread.currentThread() == null) {
            n.b("Hardcoder.HCPerfStatThread", "run error, current thread is null!");
            return;
        }
        while (Thread.currentThread() != null && !Thread.currentThread().isInterrupted()) {
            try {
                if (((ConcurrentLinkedQueue) this.f64270d).isEmpty()) {
                    synchronized (this) {
                        while (((ConcurrentLinkedQueue) this.f64270d).isEmpty()) {
                            wait();
                        }
                    }
                } else {
                    Object objPoll = ((ConcurrentLinkedQueue) this.f64270d).poll();
                    if (objPoll instanceof g) {
                        g gVar = (g) objPoll;
                        a(gVar.f64264a, gVar.f64265b, gVar.f64266c, gVar.f64267d, gVar.f64268e, gVar.f64269f);
                    } else if (objPoll instanceof d) {
                        p.a((d) objPoll);
                    }
                }
            } catch (InterruptedException e16) {
                n.b("Hardcoder.HCPerfStatThread", "Performance status thread need to interrupt:" + e16.getMessage());
                Thread.currentThread().interrupt();
                return;
            } catch (Exception e17) {
                Object[] objArr = new Object[0];
                m mVar = n.f64278a;
                if (mVar != null) {
                    mVar.printErrStackTrace("Hardcoder.HCPerfStatThread", e17, "run exception:", objArr);
                }
            }
        }
    }
}
