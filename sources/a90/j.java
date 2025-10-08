package a90;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f1714d;

    /* renamed from: e */
    public final /* synthetic */ byte[] f1715e;

    public j(String str, byte[] bArr) {
        this.f1714d = str;
        this.f1715e = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.PSIR", "[+] report sensor scene info task start running.", null);
        try {
            yo3.l.INSTANCE.Tb(this.f1714d, this.f1715e);
        } catch (Throwable th6) {
            m2.n("MicroMsg.PSIR", th6, "[sensor] unexpected exception was thrown.", new Object[0]);
        }
    }
}
