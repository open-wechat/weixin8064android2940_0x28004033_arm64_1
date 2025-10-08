package ni5;

/* loaded from: classes11.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f1 f311806d;

    /* renamed from: e */
    public final /* synthetic */ k1 f311807e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(f1 f1Var, k1 k1Var) {
        super(0);
        this.f311806d = f1Var;
        this.f311807e = k1Var;
    }

    @Override // di5.a
    public final Object invoke() throws IllegalAccessException, IllegalArgumentException {
        ti5.g gVarA = this.f311806d.a();
        if (gVarA.j() != ti5.h.f364889i) {
            return null;
        }
        boolean zF0 = gVarA.f0();
        k1 k1Var = this.f311807e;
        Object obj = ((!zF0 || qi5.f.a(qi5.e.f337489a, gVarA)) ? k1Var.f311700e.getDeclaredField("INSTANCE") : k1Var.f311700e.getEnclosingClass().getDeclaredField(gVarA.getName().h())).get(null);
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
        return obj;
    }
}
