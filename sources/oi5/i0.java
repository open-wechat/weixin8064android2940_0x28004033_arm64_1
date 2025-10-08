package oi5;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;

/* loaded from: classes14.dex */
public abstract class i0 extends j0 {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f320116e;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ i0(Method method, boolean z16, Type[] typeArr, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z16;
        if ((i16 & 4) != 0) {
            typeArr = method.getGenericParameterTypes();
            kotlin.jvm.internal.o.f(typeArr, "getGenericParameterTypes(...)");
        }
        this(method, z16, typeArr, null);
    }

    public final Object e(Object obj, Object[] args) {
        kotlin.jvm.internal.o.g(args, "args");
        return this.f320116e ? oh5.f0.f319900a : ((Method) this.f320117a).invoke(obj, Arrays.copyOf(args, args.length));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i0(Method method, boolean z16, Type[] typeArr, kotlin.jvm.internal.i iVar) {
        Type genericReturnType = method.getGenericReturnType();
        kotlin.jvm.internal.o.f(genericReturnType, "getGenericReturnType(...)");
        super(method, genericReturnType, z16 ? method.getDeclaringClass() : null, typeArr, null);
        this.f320116e = kotlin.jvm.internal.o.b(genericReturnType, Void.TYPE);
    }
}
