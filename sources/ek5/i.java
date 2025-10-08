package ek5;

import kk5.o0;

/* loaded from: classes14.dex */
public class i extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(o0 o0Var) {
        super(o0Var, null);
        if (o0Var == null) {
            b(0);
            throw null;
        }
        if (o0Var != null) {
        } else {
            b(1);
            throw null;
        }
    }

    public static /* synthetic */ void b(int i16) {
        Object[] objArr = new Object[3];
        if (i16 != 2) {
            objArr[0] = "type";
        } else {
            objArr[0] = "newType";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/TransientReceiver";
        if (i16 != 2) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "replaceType";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public String toString() {
        return "{Transient} : " + getType();
    }
}
