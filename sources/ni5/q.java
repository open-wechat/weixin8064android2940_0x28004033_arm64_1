package ni5;

import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public final class q extends t {

    /* renamed from: a, reason: collision with root package name */
    public final Method f311745a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Method method) {
        super(null);
        kotlin.jvm.internal.o.g(method, "method");
        this.f311745a = method;
    }

    @Override // ni5.t
    public String a() {
        return m4.a(this.f311745a);
    }
}
