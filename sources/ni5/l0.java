package ni5;

import java.util.Collection;

/* loaded from: classes11.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f1 f311709d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(f1 f1Var) {
        super(0);
        this.f311709d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        f1 f1Var = this.f311709d;
        f1Var.getClass();
        ki5.v[] vVarArr = f1.f311652o;
        ki5.v vVar = vVarArr[13];
        Object objInvoke = f1Var.f311661k.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "getValue(...)");
        ki5.v vVar2 = vVarArr[14];
        Object objInvoke2 = f1Var.f311662l.invoke();
        kotlin.jvm.internal.o.f(objInvoke2, "getValue(...)");
        return ph5.n0.r0((Collection) objInvoke, (Collection) objInvoke2);
    }
}
