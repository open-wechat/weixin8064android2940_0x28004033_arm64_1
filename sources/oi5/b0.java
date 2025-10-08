package oi5;

import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public final class b0 extends i0 implements i {

    /* renamed from: f, reason: collision with root package name */
    public final Object f320097f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Method method, Object obj) {
        super(method, false, null, 4, null);
        kotlin.jvm.internal.o.g(method, "method");
        this.f320097f = obj;
    }

    @Override // oi5.k
    public Object call(Object[] args) {
        kotlin.jvm.internal.o.g(args, "args");
        j.a(this, args);
        return e(this.f320097f, args);
    }
}
