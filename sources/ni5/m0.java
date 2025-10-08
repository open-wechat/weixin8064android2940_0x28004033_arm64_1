package ni5;

import java.util.Collection;

/* loaded from: classes11.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f311714d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(f1 f1Var) {
        super(0);
        this.f311714d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        f1 f1Var = this.f311714d;
        f1Var.getClass();
        ki5.v[] vVarArr = f1.f311652o;
        ki5.v vVar = vVarArr[9];
        Object objInvoke = f1Var.f311657g.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "getValue(...)");
        ki5.v vVar2 = vVarArr[11];
        Object objInvoke2 = f1Var.f311659i.invoke();
        kotlin.jvm.internal.o.f(objInvoke2, "getValue(...)");
        return ph5.n0.r0((Collection) objInvoke, (Collection) objInvoke2);
    }
}
