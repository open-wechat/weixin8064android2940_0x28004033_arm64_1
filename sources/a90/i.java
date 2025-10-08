package a90;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class i implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.PSIR", "[+] report yap task start running.", null);
        try {
            yo3.l.INSTANCE.l3();
        } catch (Throwable th6) {
            m2.n("MicroMsg.PSIR", th6, "[yap] unexpected exception was thrown.", new Object[0]);
        }
    }
}
