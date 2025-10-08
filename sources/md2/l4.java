package md2;

import wq4.a16;

/* loaded from: classes3.dex */
public abstract class l4 {
    public static final int a(a16 a16Var) {
        kotlin.jvm.internal.o.g(a16Var, "<this>");
        long j16 = ((int) a16Var.getLong(3)) - (System.currentTimeMillis() / 1000);
        if (j16 < 0) {
            return 0;
        }
        return (int) j16;
    }
}
