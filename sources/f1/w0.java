package f1;

/* loaded from: classes12.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f225351d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c3.g0 f225352e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c3.e0 f225353f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c3.l f225354g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g1.y0 f225355h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f225356i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c1.f f225357m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c3.v f225358n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(c5 c5Var, c3.g0 g0Var, c3.e0 e0Var, c3.l lVar, g1.y0 y0Var, kotlinx.coroutines.x0 x0Var, c1.f fVar, c3.v vVar) {
        super(1);
        this.f225351d = c5Var;
        this.f225352e = g0Var;
        this.f225353f = e0Var;
        this.f225354g = lVar;
        this.f225355h = y0Var;
        this.f225356i = x0Var;
        this.f225357m = fVar;
        this.f225358n = vVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d5 d5Var;
        y1.i0 it = (y1.i0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        c5 c5Var = this.f225351d;
        y1.j0 j0Var = (y1.j0) it;
        if (c5Var.b() != j0Var.i()) {
            ((j1.p4) c5Var.f224977e).setValue(Boolean.valueOf(j0Var.i()));
            c3.g0 g0Var = this.f225352e;
            if (g0Var != null) {
                if (c5Var.b()) {
                    s3 s3Var = t3.f225309a;
                    di5.l onValueChange = c5Var.f224987o;
                    di5.l onImeActionPerformed = c5Var.f224988p;
                    c3.e0 value = this.f225353f;
                    kotlin.jvm.internal.o.g(value, "value");
                    c3.e editProcessor = c5Var.f224975c;
                    kotlin.jvm.internal.o.g(editProcessor, "editProcessor");
                    c3.l imeOptions = this.f225354g;
                    kotlin.jvm.internal.o.g(imeOptions, "imeOptions");
                    kotlin.jvm.internal.o.g(onValueChange, "onValueChange");
                    kotlin.jvm.internal.o.g(onImeActionPerformed, "onImeActionPerformed");
                    c5Var.f224976d = s3Var.a(g0Var, value, editProcessor, imeOptions, onValueChange, onImeActionPerformed);
                } else {
                    p1.f(c5Var);
                }
                if (j0Var.i() && (d5Var = c5Var.f224979g) != null) {
                    kotlinx.coroutines.l.d(this.f225356i, null, null, new v0(this.f225357m, this.f225353f, c5Var, d5Var, this.f225358n, null), 3, null);
                }
            }
            if (!j0Var.i()) {
                this.f225355h.g(null);
            }
        }
        return oh5.f0.f319900a;
    }
}
