package w0;

/* loaded from: classes12.dex */
public final class g3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f387897d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f387898e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f387899f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m3 f387900g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f387901h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(boolean z16, boolean z17, boolean z18, m3 m3Var, kotlinx.coroutines.x0 x0Var) {
        super(1);
        this.f387897d = z16;
        this.f387898e = z17;
        this.f387899f = z18;
        this.f387900g = m3Var;
        this.f387901h = x0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        u2.o0 semantics = (u2.o0) obj;
        kotlin.jvm.internal.o.g(semantics, "$this$semantics");
        m3 m3Var = this.f387900g;
        u2.i iVar = new u2.i(new e3(m3Var), new f3(m3Var), this.f387897d);
        boolean z16 = this.f387898e;
        if (z16) {
            u2.l0.g(semantics, iVar);
        } else {
            u2.l0.e(semantics, iVar);
        }
        if (this.f387899f) {
            u2.l0.c(semantics, null, new d3(this.f387901h, z16, m3Var), 1, null);
        }
        return oh5.f0.f319900a;
    }
}
