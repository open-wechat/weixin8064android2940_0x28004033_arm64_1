package l84;

import gf5.kc0;

/* loaded from: classes9.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final int a(kc0 kc0Var) {
        kotlin.jvm.internal.o.g(kc0Var, "<this>");
        int iOrdinal = kc0Var.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        if (iOrdinal == 1 || iOrdinal == 2) {
            return 3;
        }
        if (iOrdinal == 3) {
            return 2;
        }
        throw new oh5.j();
    }
}
