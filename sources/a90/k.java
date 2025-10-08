package a90;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ byte[] f1720d;

    public k(byte[] bArr) {
        this.f1720d = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.PSIR", "[+] report turing owner task start running.", null);
        try {
            yo3.l.INSTANCE.l2(this.f1720d);
        } catch (Throwable th6) {
            m2.n("MicroMsg.PSIR", th6, "[TuringOwner] unexpected exception was thrown.", new Object[0]);
        }
    }
}
