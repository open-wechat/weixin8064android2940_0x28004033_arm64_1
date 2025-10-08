package oi5;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;

/* loaded from: classes14.dex */
public final class o extends j0 {
    /* JADX WARN: Illegal instructions before constructor call */
    public o(Constructor constructor) {
        kotlin.jvm.internal.o.g(constructor, "constructor");
        Class declaringClass = constructor.getDeclaringClass();
        kotlin.jvm.internal.o.f(declaringClass, "getDeclaringClass(...)");
        Class declaringClass2 = constructor.getDeclaringClass();
        Class<?> declaringClass3 = declaringClass2.getDeclaringClass();
        Class<?> cls = (declaringClass3 == null || Modifier.isStatic(declaringClass2.getModifiers())) ? null : declaringClass3;
        Type[] genericParameterTypes = constructor.getGenericParameterTypes();
        kotlin.jvm.internal.o.f(genericParameterTypes, "getGenericParameterTypes(...)");
        super(constructor, declaringClass, cls, genericParameterTypes, null);
    }

    @Override // oi5.k
    public Object call(Object[] args) {
        kotlin.jvm.internal.o.g(args, "args");
        j.a(this, args);
        return ((Constructor) this.f320117a).newInstance(Arrays.copyOf(args, args.length));
    }
}
