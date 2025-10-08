package oi5;

import java.lang.reflect.Method;
import java.util.Arrays;

/* loaded from: classes14.dex */
public final class m0 extends n0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(Method unboxMethod) {
        super(unboxMethod, ph5.b0.c(unboxMethod.getDeclaringClass()), null);
        kotlin.jvm.internal.o.g(unboxMethod, "unboxMethod");
    }

    @Override // oi5.k
    public Object call(Object[] args) {
        kotlin.jvm.internal.o.g(args, "args");
        j.a(this, args);
        Object obj = args[0];
        Object[] objArrR = args.length <= 1 ? new Object[0] : ph5.v.r(args, 1, args.length);
        return this.f320124a.invoke(obj, Arrays.copyOf(objArrR, objArrR.length));
    }
}
