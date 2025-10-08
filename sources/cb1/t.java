package cb1;

/* loaded from: classes8.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f21670d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar) {
        super(0);
        this.f21670d = vVar;
    }

    @Override // di5.a
    public Object invoke() {
        u0 u0Var = this.f21670d.f21691i;
        if (u0Var != null) {
            u0Var.q();
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("blinkWrapper");
        throw null;
    }
}
