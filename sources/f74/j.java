package f74;

import vj.ka;

/* loaded from: classes.dex */
public final class j {
    public j(kotlin.jvm.internal.i iVar) {
    }

    public final String a(ka kaVar) {
        int iOrdinal;
        if (kaVar == null || (iOrdinal = kaVar.ordinal()) == 0) {
            return "idle";
        }
        if (iOrdinal == 1) {
            return "playing";
        }
        if (iOrdinal == 2) {
            return "loading";
        }
        if (iOrdinal == 3) {
            return "paused";
        }
        throw new oh5.j();
    }
}
