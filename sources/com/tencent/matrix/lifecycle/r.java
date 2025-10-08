package com.tencent.matrix.lifecycle;

import android.app.Application;
import com.eclipsesource.mmv8.Platform;
import java.util.Arrays;

/* loaded from: classes11.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final r f34199d = new r();

    public r() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String strZ0;
        Object[] objArr = new Object[1];
        Application application = f0.f34106a;
        kotlin.jvm.internal.o.d(application);
        if (vi.m.c(application)) {
            strZ0 = "Main";
        } else {
            Application application2 = f0.f34106a;
            kotlin.jvm.internal.o.d(application2);
            String strB = vi.m.b(application2);
            kotlin.jvm.internal.o.f(strB, "MatrixUtil.getProcessName(application!!)");
            Object[] array = wk5.n0.b0(strB, new String[]{":"}, false, 0, 6, null).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            strZ0 = strArr.length > 1 ? wk5.p0.z0(strArr[1], 10) : Platform.UNKNOWN;
        }
        objArr[0] = strZ0;
        String str = String.format("%-10.10s", Arrays.copyOf(objArr, 1));
        kotlin.jvm.internal.o.f(str, "java.lang.String.format(format, *args)");
        return "Matrix.lifecycle.Logger_".concat(str);
    }
}
