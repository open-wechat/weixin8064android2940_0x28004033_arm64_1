package j61;

/* loaded from: classes6.dex */
public final class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f277533d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f277534e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f277535f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f277536g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f277537h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ n0 f277538i;

    public m0(com.tencent.mm.plugin.appbrand.y yVar, int i16, String str, String str2, int i17, n0 n0Var) {
        this.f277533d = yVar;
        this.f277534e = i16;
        this.f277535f = str;
        this.f277536g = str2;
        this.f277537h = i17;
        this.f277538i = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n0 n0Var = this.f277538i;
        int i16 = this.f277537h;
        com.tencent.mm.plugin.appbrand.y yVar = this.f277533d;
        try {
            yVar.a(i16, n0Var.o(yVar.getRuntime().d0().c0(this.f277534e, this.f277535f, this.f277536g) ? "ok" : "fail"));
        } catch (UnsupportedOperationException unused) {
            yVar.a(i16, n0Var.o("fail:not supported"));
        }
    }
}
