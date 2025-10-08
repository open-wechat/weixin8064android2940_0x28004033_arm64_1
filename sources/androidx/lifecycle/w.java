package androidx.lifecycle;

import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;

/* loaded from: classes4.dex */
public abstract class w {
    public static final q a(o coroutineScope) {
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl;
        boolean z16;
        kotlin.jvm.internal.o.g(coroutineScope, "$this$coroutineScope");
        do {
            AtomicReference atomicReference = coroutineScope.f7314a;
            LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl2 = (LifecycleCoroutineScopeImpl) atomicReference.get();
            if (lifecycleCoroutineScopeImpl2 == null) {
                z16 = true;
                Object objA = r3.a(null, 1, null);
                kotlinx.coroutines.o0 o0Var = p1.f293214a;
                lifecycleCoroutineScopeImpl = new LifecycleCoroutineScopeImpl(coroutineScope, ((b3) objA).plus(((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h));
                while (true) {
                    if (atomicReference.compareAndSet(null, lifecycleCoroutineScopeImpl)) {
                        break;
                    }
                    if (atomicReference.get() != null) {
                        z16 = false;
                        break;
                    }
                }
            } else {
                return lifecycleCoroutineScopeImpl2;
            }
        } while (!z16);
        kotlinx.coroutines.o0 o0Var2 = p1.f293214a;
        kotlinx.coroutines.l.d(lifecycleCoroutineScopeImpl, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h, null, new r(lifecycleCoroutineScopeImpl, null), 2, null);
        return lifecycleCoroutineScopeImpl;
    }
}
