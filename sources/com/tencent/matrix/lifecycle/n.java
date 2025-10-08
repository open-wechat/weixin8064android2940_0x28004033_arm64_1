package com.tencent.matrix.lifecycle;

/* loaded from: classes6.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public static final n f34117d = new n();

    public n() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String task = (String) obj;
        long jLongValue = ((Number) obj2).longValue();
        kotlin.jvm.internal.o.g(task, "task");
        vi.j.b("Matrix.Lifecycle.Thread", "heavy task(cost " + jLongValue + "ms):" + task, new Object[0]);
        return oh5.f0.f319900a;
    }
}
