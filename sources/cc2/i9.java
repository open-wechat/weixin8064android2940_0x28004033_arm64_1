package cc2;

/* loaded from: classes.dex */
public abstract class i9 {
    public static void a(p8 p8Var, boolean z16, Integer num, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            num = null;
        }
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        new h9(p8Var, 2).z(z16, num);
    }
}
