package kotlinx.coroutines.sync;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public abstract class c {
    public static /* synthetic */ Object a(d dVar, Object obj, Continuation continuation, int i16, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lock");
        }
        if ((i16 & 1) != 0) {
            obj = null;
        }
        return ((k) dVar).b(obj, continuation);
    }

    public static /* synthetic */ void b(d dVar, Object obj, int i16, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unlock");
        }
        if ((i16 & 1) != 0) {
            obj = null;
        }
        ((k) dVar).d(obj);
    }
}
