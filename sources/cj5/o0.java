package cj5;

/* loaded from: classes14.dex */
public abstract class o0 {

    /* renamed from: a, reason: collision with root package name */
    public static final sj5.c f24321a;

    /* renamed from: b, reason: collision with root package name */
    public static final sj5.b f24322b;

    static {
        sj5.c cVar = new sj5.c("kotlin.jvm.JvmField");
        f24321a = cVar;
        sj5.b.l(cVar);
        sj5.b.l(new sj5.c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        f24322b = sj5.b.e("kotlin/jvm/internal/RepeatableContainer");
    }

    public static final String a(String propertyName) {
        kotlin.jvm.internal.o.g(propertyName, "propertyName");
        if (c(propertyName)) {
            return propertyName;
        }
        return "get" + rk5.a.a(propertyName);
    }

    public static final String b(String propertyName) {
        String strA;
        kotlin.jvm.internal.o.g(propertyName, "propertyName");
        StringBuilder sb6 = new StringBuilder("set");
        if (c(propertyName)) {
            strA = propertyName.substring(2);
            kotlin.jvm.internal.o.f(strA, "substring(...)");
        } else {
            strA = rk5.a.a(propertyName);
        }
        sb6.append(strA);
        return sb6.toString();
    }

    public static final boolean c(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        if (!wk5.i0.w(name, "is", false) || name.length() == 2) {
            return false;
        }
        char cCharAt = name.charAt(2);
        return kotlin.jvm.internal.o.i(97, cCharAt) > 0 || kotlin.jvm.internal.o.i(cCharAt, 122) > 0;
    }
}
