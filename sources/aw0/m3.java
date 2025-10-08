package aw0;

/* loaded from: classes3.dex */
public class m3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9822e;

    public m3(n3 n3Var, String str, int i16) {
        this.f9821d = str;
        this.f9822e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f9822e;
        String str = this.f9821d;
        b3.G(str, i16);
        t2 t2VarG = b3.g(str);
        if (t2VarG == null || t2VarG.f9972i == 199) {
            return;
        }
        if (t2VarG.j()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoService", "start complete online video", null);
            b3.L(str);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoService", "start complete offline video", null);
            b3.M(str);
        }
    }
}
