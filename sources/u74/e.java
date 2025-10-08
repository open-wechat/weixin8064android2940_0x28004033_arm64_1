package u74;

import vj.ka;

/* loaded from: classes9.dex */
public final class e {
    public e(kotlin.jvm.internal.i iVar) {
    }

    public final int a(ka kaVar) {
        kotlin.jvm.internal.o.g(kaVar, "<this>");
        int iOrdinal = kaVar.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        if (iOrdinal == 1 || iOrdinal == 2) {
            return 3;
        }
        return iOrdinal != 3 ? 0 : 2;
    }
}
