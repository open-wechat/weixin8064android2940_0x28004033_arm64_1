package ag1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r f3043d;

    public p(r rVar) {
        this.f3043d = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar;
        this.f3043d.f3052h = true;
        while (true) {
            long j16 = this.f3043d.f3047c.get();
            r rVar = this.f3043d;
            y yVar = null;
            if (rVar.f3051g) {
                m2.j("MicroMsg.BackupFlowQueue", "backup flow close index:%d, outIndex:%d", Long.valueOf(rVar.f3046b.get()), Long.valueOf(j16));
                this.f3043d.f3052h = false;
                m2.j("MicroMsg.BackupFlowQueue", "outTask end", null);
                return;
            }
            synchronized (rVar.f3047c) {
                y yVar2 = (y) rVar.f3045a.get(Long.valueOf(rVar.f3047c.get()));
                if (yVar2 != null) {
                    rVar.f3045a.remove(Long.valueOf(rVar.f3047c.get()));
                    rVar.f3047c.addAndGet(1L);
                    yVar = yVar2;
                }
            }
            if (yVar != null) {
                this.f3043d.f3054j.addAndGet(-yVar.f3134c);
                this.f3043d.f3050f.c();
                this.f3043d.getClass();
                m2.j("MicroMsg.BackupFlowQueue", "outTask flowData hashCode:%d, outIndex:%d, sendSeqCount:%d, cacheSize:%d", Integer.valueOf(yVar.hashCode()), Long.valueOf(j16), Integer.valueOf(hg1.i.f261351g.size()), Long.valueOf(this.f3043d.f3054j.get()));
                Object obj = yVar.f3133b;
                if (obj != null && (zVar = yVar.f3132a) != null) {
                    zVar.a(obj);
                }
            } else {
                this.f3043d.f3049e.b();
                this.f3043d.f3049e.a(200L);
            }
        }
    }
}
