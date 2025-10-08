package kotlinx.coroutines.internal;

import kotlinx.coroutines.b1;

/* loaded from: classes12.dex */
public abstract class e0 {
    public abstract d a();

    public final boolean b(e0 e0Var) {
        d dVarA;
        d dVarA2 = a();
        return (dVarA2 == null || (dVarA = e0Var.a()) == null || dVarA2.g() >= dVarA.g()) ? false : true;
    }

    public abstract Object c(Object obj);

    public String toString() {
        return getClass().getSimpleName() + '@' + b1.a(this);
    }
}
