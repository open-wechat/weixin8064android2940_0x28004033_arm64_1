package kotlin.jvm.internal;

import java.io.Serializable;

/* loaded from: classes8.dex */
public abstract class q implements k, Serializable {
    private final int arity;

    public q(int i16) {
        this.arity = i16;
    }

    @Override // kotlin.jvm.internal.k
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String strI = i0.f292783a.i(this);
        o.f(strI, "renderLambdaToString(...)");
        return strI;
    }
}
