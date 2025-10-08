package a90;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f1723d;

    public l(int i16) {
        this.f1723d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.PSIR", "[+] report finder task start running.", null);
        try {
            yo3.l.INSTANCE.We(this.f1723d);
        } catch (Throwable th6) {
            m2.n("MicroMsg.PSIR", th6, "[finder] unexpected exception was thrown.", new Object[0]);
        }
    }
}
