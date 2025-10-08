package vh5;

import kotlin.coroutines.Continuation;
import th5.m;

/* loaded from: classes12.dex */
public abstract class j extends a {
    public j(Continuation continuation) {
        super(continuation);
        if (continuation != null) {
            if (!(continuation.getContext() == m.f364638d)) {
                throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
            }
        }
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        return m.f364638d;
    }
}
