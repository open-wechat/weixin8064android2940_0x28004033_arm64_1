package hi2;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public interface a0 extends iq1.m {
    @Override // iq1.m
    default Object a(Continuation continuation) {
        return d(continuation);
    }

    @Override // iq1.m
    default void b() {
    }

    @Override // iq1.m
    default void c(Object obj) {
        e1 value = (e1) obj;
        kotlin.jvm.internal.o.g(value, "value");
    }

    Object d(Continuation continuation);

    @Override // iq1.m
    default z getKey() {
        return new z("");
    }
}
