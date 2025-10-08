package ut;

/* loaded from: classes6.dex */
public class t2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f375535d;

    /* renamed from: e */
    public final /* synthetic */ String f375536e;

    /* renamed from: f */
    public final /* synthetic */ byte[] f375537f;

    public t2(u2 u2Var, String str, String str2, byte[] bArr) {
        this.f375535d = str;
        this.f375536e = str2;
        this.f375537f = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupCore.MsgSynchronize", "start MsgSynchronizeServer", null);
        if (n73.k.f309290f == null) {
            n73.k.f309290f = new n73.k();
        }
        n73.k.f309290f.d(this.f375535d, this.f375536e, this.f375537f, "");
    }
}
