package oi5;

import java.lang.reflect.Constructor;
import java.lang.reflect.Type;

/* loaded from: classes14.dex */
public final class m extends j0 {
    /* JADX WARN: Illegal instructions before constructor call */
    public m(Constructor constructor) {
        kotlin.jvm.internal.o.g(constructor, "constructor");
        Class declaringClass = constructor.getDeclaringClass();
        kotlin.jvm.internal.o.f(declaringClass, "getDeclaringClass(...)");
        Type[] genericParameterTypes = constructor.getGenericParameterTypes();
        kotlin.jvm.internal.o.f(genericParameterTypes, "getGenericParameterTypes(...)");
        super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : ph5.v.r(genericParameterTypes, 0, genericParameterTypes.length - 1)), null);
    }

    @Override // oi5.k
    public Object call(Object[] args) {
        kotlin.jvm.internal.o.g(args, "args");
        j.a(this, args);
        Constructor constructor = (Constructor) this.f320117a;
        kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0(2);
        l0Var.b(args);
        l0Var.a(null);
        return constructor.newInstance(l0Var.d(new Object[l0Var.c()]));
    }
}
