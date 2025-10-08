package a90;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f1724d;

    /* renamed from: e */
    public final /* synthetic */ String f1725e;

    /* renamed from: f */
    public final /* synthetic */ long f1726f;

    /* renamed from: g */
    public final /* synthetic */ int f1727g;

    /* renamed from: h */
    public final /* synthetic */ String f1728h;

    public m(int i16, String str, long j16, int i17, String str2) {
        this.f1724d = i16;
        this.f1725e = str;
        this.f1726f = j16;
        this.f1727g = i17;
        this.f1728h = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.PSIR", "[+] report sre start running.", null);
        try {
            yo3.l.INSTANCE.a(this.f1724d, this.f1725e, this.f1726f, this.f1727g, this.f1728h);
        } catch (Throwable th6) {
            m2.n("MicroMsg.PSIR", th6, "[sre] unexpected exception was thrown.", new Object[0]);
        }
    }
}
