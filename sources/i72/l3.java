package i72;

/* loaded from: classes.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m3 f267837d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f267838e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(m3 m3Var, int i16) {
        super(0);
        this.f267837d = m3Var;
        this.f267838e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        m3 m3Var = this.f267837d;
        wa2.i0 i0Var = m3Var.f267848m;
        if (i0Var != null) {
            i0Var.a(this.f267838e, 2);
        }
        wa2.i0 i0Var2 = m3Var.f267848m;
        if (i0Var2 != null) {
            i0Var2.b();
        }
        return oh5.f0.f319900a;
    }
}
