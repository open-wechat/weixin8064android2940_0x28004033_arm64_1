package qo4;

/* loaded from: classes4.dex */
public final class b2 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f338474a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a2 f338475b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f338476c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f338477d;

    public b2(String str, a2 a2Var, String str2, String str3) {
        this.f338474a = str;
        this.f338475b = a2Var;
        this.f338476c = str2;
        this.f338477d = str3;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenBusinessViewAsLiteAppHandler", "handle for sessionId:" + this.f338474a + ", start fail", null);
        e2.f338499a.b(this.f338476c, this.f338477d, this.f338474a, -3, null, null);
        a2 a2Var = this.f338475b;
        if (a2Var != null) {
            a2Var.c();
        }
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenBusinessViewAsLiteAppHandler", "handle for sessionId:" + this.f338474a + ", start success", null);
    }
}
