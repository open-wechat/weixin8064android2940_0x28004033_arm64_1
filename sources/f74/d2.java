package f74;

/* loaded from: classes9.dex */
public final class d2 implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f226647a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v2 f226648b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f226649c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f226650d;

    public d2(boolean z16, v2 v2Var, String str, String str2) {
        this.f226647a = z16;
        this.f226648b = v2Var;
        this.f226649c = str;
        this.f226650d = str2;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "launchApplicationWithUrl onLaunchApp launchSuccess: " + z16 + ", launchCancel: " + z17, null);
        if (z17 || z16) {
            return;
        }
        boolean z18 = this.f226647a;
        v2 v2Var = this.f226648b;
        if (z18) {
            v2Var.gotoAppInstallPage(this.f226649c);
        } else {
            v2Var.goToWebPage(this.f226650d, -1L);
        }
    }
}
