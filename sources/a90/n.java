package a90;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f1730d;

    public n(int i16) {
        this.f1730d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.PSIR", "[+] report task start running.", null);
        try {
            yo3.l.INSTANCE.y6(this.f1730d, 1008);
        } catch (Throwable th6) {
            m2.n("MicroMsg.PSIR", th6, "unexpected exception was thrown.", new Object[0]);
        }
    }
}
