package oi5;

import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public final class c0 extends i0 implements i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Method method) {
        super(method, false, null, 4, null);
        kotlin.jvm.internal.o.g(method, "method");
    }

    @Override // oi5.k
    public Object call(Object[] args) {
        kotlin.jvm.internal.o.g(args, "args");
        j.a(this, args);
        return e(null, args);
    }
}
