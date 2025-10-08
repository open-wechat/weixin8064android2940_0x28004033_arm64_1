package oi5;

import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* loaded from: classes14.dex */
public final class e0 extends i0 implements i {

    /* renamed from: f, reason: collision with root package name */
    public final Object[] f320112f;

    /* JADX WARN: Illegal instructions before constructor call */
    public e0(Method method, Object[] boundReceiverComponents) {
        kotlin.jvm.internal.o.g(method, "method");
        kotlin.jvm.internal.o.g(boundReceiverComponents, "boundReceiverComponents");
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        kotlin.jvm.internal.o.f(genericParameterTypes, "getGenericParameterTypes(...)");
        super(method, false, (Type[]) ph5.z.F(genericParameterTypes, boundReceiverComponents.length).toArray(new Type[0]), null);
        this.f320112f = boundReceiverComponents;
    }

    @Override // oi5.k
    public Object call(Object[] args) {
        kotlin.jvm.internal.o.g(args, "args");
        j.a(this, args);
        kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0(2);
        l0Var.b(this.f320112f);
        l0Var.b(args);
        return e(null, l0Var.d(new Object[l0Var.c()]));
    }
}
