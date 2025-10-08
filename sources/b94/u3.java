package b94;

import urgen.ur_0025.UR_6E34;

/* loaded from: classes.dex */
public final class u3 {
    public u3(kotlin.jvm.internal.i iVar) {
    }

    public static void a(u3 u3Var, String key, boolean z16, long j16, String sessionId, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            j16 = 0;
        }
        if ((i16 & 8) != 0) {
            sessionId = "";
        }
        u3Var.getClass();
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        UR_6E34.UR_E20A(key, z16, j16, sessionId);
    }
}
