package wj5;

import kk5.c2;

/* loaded from: classes11.dex */
public final class q implements lk5.f {
    public static /* synthetic */ void b(int i16) {
        Object[] objArr = new Object[3];
        if (i16 != 1) {
            objArr[0] = "a";
        } else {
            objArr[0] = "b";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
        objArr[2] = "equals";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // lk5.f
    public boolean a(c2 c2Var, c2 c2Var2) {
        if (c2Var == null) {
            b(0);
            throw null;
        }
        if (c2Var2 != null) {
            return c2Var.equals(c2Var2);
        }
        b(1);
        throw null;
    }
}
