package nt0;

/* loaded from: classes9.dex */
public class a implements Runnable {
    public a(b bVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (b.b()) {
                ql3.f.INSTANCE.idkeyStat(226L, 1L, 1L, false);
            }
        } catch (Exception e16) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AccInfoCacheInWorker", "init Exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
        }
    }
}
