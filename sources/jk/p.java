package jk;

import android.content.Intent;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public interface p {
    boolean a();

    void b();

    Object c(Continuation continuation);

    void d(o oVar);

    Object e(Continuation continuation);

    default void f(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
    }

    Object g(Continuation continuation);

    default void h(int i16, String str) {
    }

    Object i(Continuation continuation);

    boolean j();

    boolean k();

    void release();
}
