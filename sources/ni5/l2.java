package ni5;

/* loaded from: classes14.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f311710d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q2 f311711e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(n2 n2Var, q2 q2Var) {
        super(0);
        this.f311710d = n2Var;
        this.f311711e = q2Var;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        mj5.c cVar;
        yi5.g gVarA = n2.a(this.f311710d);
        if (gVarA == null || (cVar = gVarA.f437113b) == null) {
            str = null;
        } else {
            str = cVar.f305641a == mj5.b.f305638o ? cVar.f305646f : null;
        }
        if (str == null) {
            return null;
        }
        if (str.length() > 0) {
            return this.f311711e.f311748e.getClassLoader().loadClass(wk5.i0.s(str, '/', '.', false, 4, null));
        }
        return null;
    }
}
