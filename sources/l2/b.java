package l2;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class b {
    public static /* synthetic */ Object a(c cVar, n nVar, Continuation continuation, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: awaitPointerEvent");
        }
        if ((i16 & 1) != 0) {
            nVar = n.Main;
        }
        return ((o0) cVar).b(nVar, continuation);
    }
}
