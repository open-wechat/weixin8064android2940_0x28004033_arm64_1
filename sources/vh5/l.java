package vh5;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class l extends d implements kotlin.jvm.internal.k {
    private final int arity;

    public l(int i16, Continuation continuation) {
        super(continuation);
        this.arity = i16;
    }

    @Override // kotlin.jvm.internal.k
    public int getArity() {
        return this.arity;
    }

    @Override // vh5.a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strH = i0.f292783a.h(this);
        o.f(strH, "renderLambdaToString(...)");
        return strH;
    }
}
