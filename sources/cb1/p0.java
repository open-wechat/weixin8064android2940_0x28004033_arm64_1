package cb1;

/* loaded from: classes8.dex */
public abstract class p0 {
    public static final boolean a(j0 j0Var, j0 j0Var2) {
        kotlin.jvm.internal.o.g(j0Var, "<this>");
        if (j0Var2 == null) {
            return true;
        }
        if (kotlin.jvm.internal.o.b(j0Var2, j0Var)) {
            return false;
        }
        int i16 = j0Var.f21567c;
        int i17 = j0Var2.f21567c;
        if (i16 <= i17) {
            return j0Var2.f21569e == j0Var.f21569e && i17 == i16;
        }
        return true;
    }
}
