package o73;

import com.tencent.mm.mmfg.MMFG;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final j f317166d = new j();

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = l.f317168a;
        if (l.f317169b == 0) {
            m2.j("MicroMsg.MMFGWrapper", "MMFG release " + l.f317169b + ", but no need to release", null);
            return;
        }
        m2.j("MicroMsg.MMFGWrapper", "MMFG release " + l.f317169b + ", synchronized start waiting", null);
        synchronized (lVar) {
            if (l.f317171d) {
                m2.j("MicroMsg.MMFGWrapper", "MMFG release " + l.f317169b + ", but isProcessing, so skip", null);
                lVar.c();
                return;
            }
            if (l.f317169b != 0) {
                m2.j("MicroMsg.MMFGWrapper", "MMFG release " + l.f317169b, null);
                long j16 = l.f317169b;
                l.f317169b = 0L;
                MMFG.nRelease(j16);
            }
        }
    }
}
