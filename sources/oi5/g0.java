package oi5;

import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public final class g0 extends i0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Method method) {
        super(method, true, null, 4, null);
        kotlin.jvm.internal.o.g(method, "method");
    }

    @Override // oi5.k
    public Object call(Object[] args) {
        kotlin.jvm.internal.o.g(args, "args");
        j.a(this, args);
        d(ph5.z.L(args));
        return e(null, args.length <= 1 ? new Object[0] : ph5.v.r(args, 1, args.length));
    }
}
