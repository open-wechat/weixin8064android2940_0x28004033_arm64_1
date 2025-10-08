package eb5;

/* loaded from: classes14.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ wa5.v f220207d;

    /* renamed from: e */
    public final /* synthetic */ wa5.v f220208e;

    /* renamed from: f */
    public final /* synthetic */ a1 f220209f;

    /* renamed from: g */
    public final /* synthetic */ String f220210g;

    /* renamed from: h */
    public final /* synthetic */ String f220211h;

    /* renamed from: i */
    public final /* synthetic */ boolean f220212i;

    /* renamed from: m */
    public final /* synthetic */ n f220213m;

    /* renamed from: n */
    public final /* synthetic */ boolean f220214n;

    /* renamed from: o */
    public final /* synthetic */ p f220215o;

    /* renamed from: p */
    public final /* synthetic */ m f220216p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(wa5.v vVar, wa5.v vVar2, a1 a1Var, String str, String str2, boolean z16, n nVar, boolean z17, p pVar, m mVar) {
        super(0);
        this.f220207d = vVar;
        this.f220208e = vVar2;
        this.f220209f = a1Var;
        this.f220210g = str;
        this.f220211h = str2;
        this.f220212i = z16;
        this.f220213m = nVar;
        this.f220214n = z17;
        this.f220215o = pVar;
        this.f220216p = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        wa5.v vVar = this.f220207d;
        wa5.v vVar2 = this.f220208e;
        wa5.v vVarB = wa5.w.b(vVar, vVar2);
        StringBuilder sb6 = new StringBuilder();
        a1 a1Var = this.f220209f;
        sb6.append(a1Var.f220152b);
        sb6.append(". reset:");
        sb6.append(this.f220210g);
        sb6.append(". ");
        sb6.append(this.f220211h);
        sb6.append(". ");
        sb6.append(this.f220212i ? "skipped. " : "");
        sb6.append("containerSize=");
        n nVar = this.f220213m;
        sb6.append(wa5.h.f(nVar.f220288a));
        sb6.append(", contentSize=");
        sb6.append(wa5.h.f(nVar.f220289b));
        sb6.append(", contentOriginSize=");
        sb6.append(wa5.h.f(nVar.f220290c));
        sb6.append(", contentScale=");
        sb6.append(db5.o.a(nVar.f220292e));
        sb6.append(", alignment=");
        sb6.append(db5.c.a(nVar.f220293f));
        sb6.append(", rtlLayoutDirection=");
        sb6.append(nVar.f220294g);
        sb6.append(", rotation=");
        sb6.append(nVar.f220291d);
        sb6.append(", scalesCalculator=");
        sb6.append(nVar.f220296i);
        sb6.append(", readMode=");
        sb6.append(nVar.f220295h);
        sb6.append(". keepTransform=false. hasUserActions=");
        sb6.append(this.f220214n);
        sb6.append(". diffResult=");
        sb6.append(this.f220215o);
        sb6.append(", animationRunning=(");
        cb5.p0 p0Var = (cb5.p0) a1Var.f220153c;
        cb5.j jVar = p0Var.f21975b;
        sb6.append(jVar != null && jVar.f21943j);
        sb6.append(',');
        cb5.h hVar = p0Var.f21976c;
        sb6.append(hVar != null && hVar.f21925i);
        sb6.append("). minScale=");
        m mVar = this.f220216p;
        sb6.append(wa5.b.c(mVar.f220281a, 4));
        sb6.append(", mediumScale=");
        sb6.append(wa5.b.c(mVar.f220282b, 4));
        sb6.append(", maxScale=");
        sb6.append(wa5.b.c(mVar.f220283c, 4));
        sb6.append(", baseTransform=");
        sb6.append(wa5.w.c(vVar));
        sb6.append(", userTransform=");
        sb6.append(wa5.w.c(vVar2));
        sb6.append(", transform=");
        sb6.append(wa5.w.c(vVarB));
        return sb6.toString();
    }
}
