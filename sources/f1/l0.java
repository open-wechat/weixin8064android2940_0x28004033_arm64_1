package f1;

/* loaded from: classes12.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3.g0 f225159d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f225160e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c3.e0 f225161f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c3.l f225162g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(c3.g0 g0Var, c5 c5Var, c3.e0 e0Var, c3.l lVar) {
        super(1);
        this.f225159d = g0Var;
        this.f225160e = c5Var;
        this.f225161f = e0Var;
        this.f225162g = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j1.a2 DisposableEffect = (j1.a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        if (this.f225159d != null) {
            c5 c5Var = this.f225160e;
            if (c5Var.b()) {
                c5Var.f224976d = t3.f225309a.a(this.f225159d, this.f225161f, c5Var.f224975c, this.f225162g, c5Var.f224987o, c5Var.f224988p);
            }
        }
        return new k0();
    }
}
