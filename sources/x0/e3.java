package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public abstract class e3 {
    public static /* synthetic */ Object a(f3 f3Var, w0.k2 k2Var, di5.p pVar, Continuation continuation, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scroll");
        }
        if ((i16 & 1) != 0) {
            k2Var = w0.k2.Default;
        }
        return f3Var.a(k2Var, pVar, continuation);
    }
}
