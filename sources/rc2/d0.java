package rc2;

/* loaded from: classes.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f344168d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f0 f0Var) {
        super(1);
        this.f344168d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (ph5.c0.i(7, 19).contains(Integer.valueOf(((Number) obj).intValue()))) {
            yk2.a aVar = this.f344168d.I;
            if (aVar == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            aVar.l2();
        }
        return oh5.f0.f319900a;
    }
}
