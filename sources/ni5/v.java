package ni5;

import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public final class v extends y {

    /* renamed from: a, reason: collision with root package name */
    public final Method f311784a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f311785b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Method getterMethod, Method method) {
        super(null);
        kotlin.jvm.internal.o.g(getterMethod, "getterMethod");
        this.f311784a = getterMethod;
        this.f311785b = method;
    }

    @Override // ni5.y
    public String a() {
        return m4.a(this.f311784a);
    }
}
