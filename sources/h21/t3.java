package h21;

/* loaded from: classes4.dex */
public class t3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f258377d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s3 f258378e;

    public t3(s3 s3Var, String str) {
        this.f258378e = s3Var;
        this.f258377d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        s3 s3Var = this.f258378e;
        try {
            b5 b5VarG1 = s3Var.G1(this.f258377d, "appId", "versionInfo", "nickname", "bigHeadURL", "smallHeadURL", "appInfo", "dynamicInfo");
            if (b5VarG1 == null) {
                return;
            }
            s3Var.c2(b5VarG1);
            s3.X1(s3Var, b5VarG1);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WxaAttrStorageWC", e16, "flushContactInMainDB", new Object[0]);
        }
    }
}
