package com.tencent.matrix.lifecycle.supervisor;

import com.eclipsesource.mmv8.Platform;

/* loaded from: classes10.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f34237d = new c0();

    public c0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        StringBuilder sb6 = new StringBuilder("Matrix.ProcessSupervisor_");
        d0.f34247k.getClass();
        if (vi.m.c(d0.f34239c)) {
            str = "Main";
        } else {
            String strB = vi.m.b(d0.f34239c);
            kotlin.jvm.internal.o.f(strB, "MatrixUtil.getProcessName(application)");
            Object[] array = wk5.n0.b0(strB, new String[]{":"}, false, 0, 6, null).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            str = strArr.length > 1 ? strArr[1] : Platform.UNKNOWN;
        }
        sb6.append(str);
        return sb6.toString();
    }
}
