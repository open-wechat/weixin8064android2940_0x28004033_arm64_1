package ni5;

import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public abstract class m4 {
    public static final String a(Method method) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        kotlin.jvm.internal.o.f(parameterTypes, "getParameterTypes(...)");
        sb6.append(ph5.z.Y(parameterTypes, "", "(", ")", 0, null, l4.f311713d, 24, null));
        Class<?> returnType = method.getReturnType();
        kotlin.jvm.internal.o.f(returnType, "getReturnType(...)");
        sb6.append(zi5.i.b(returnType));
        return sb6.toString();
    }
}
