package com.tencent.matrix.lifecycle;

/* loaded from: classes6.dex */
public final class o extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public static final o f34118d = new o();

    public o() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String thread = (String) obj;
        String stacktrace = (String) obj2;
        long jLongValue = ((Number) obj3).longValue();
        kotlin.jvm.internal.o.g(thread, "thread");
        kotlin.jvm.internal.o.g(stacktrace, "stacktrace");
        vi.j.b("Matrix.Lifecycle.Thread", "thread: " + thread + ", cost: " + jLongValue + ", " + stacktrace, new Object[0]);
        return oh5.f0.f319900a;
    }
}
