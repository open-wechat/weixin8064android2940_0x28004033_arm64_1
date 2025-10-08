package oi5;

import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* loaded from: classes14.dex */
public final class d0 extends i0 implements i {

    /* renamed from: f, reason: collision with root package name */
    public final Object f320110f;

    /* JADX WARN: Illegal instructions before constructor call */
    public d0(Method method, Object obj) {
        kotlin.jvm.internal.o.g(method, "method");
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        kotlin.jvm.internal.o.f(genericParameterTypes, "getGenericParameterTypes(...)");
        super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : ph5.v.r(genericParameterTypes, 1, genericParameterTypes.length)), null);
        this.f320110f = obj;
    }

    @Override // oi5.k
    public Object call(Object[] args) {
        kotlin.jvm.internal.o.g(args, "args");
        j.a(this, args);
        kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0(2);
        l0Var.a(this.f320110f);
        l0Var.b(args);
        return e(null, l0Var.d(new Object[l0Var.c()]));
    }
}
