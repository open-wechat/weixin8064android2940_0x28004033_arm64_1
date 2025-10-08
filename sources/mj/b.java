package mj;

import dj.a0;
import hi5.e;
import kotlin.jvm.internal.o;
import rd5.t0;

/* loaded from: classes7.dex */
public abstract class b {
    public static final void a(a0 actionType, String posId, String aid, int i16, String str, String str2) {
        o.g(actionType, "actionType");
        o.g(posId, "posId");
        o.g(aid, "aid");
        int iOrdinal = actionType.ordinal();
        if (((iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) ? 1.0E-4f : 1.0E-5f) < e.f262034d.b()) {
            return;
        }
        ((t0) t0.f344539d).g(new a(posId, aid, actionType, i16, str, str2));
    }

    public static /* synthetic */ void b(a0 a0Var, String str, String str2, int i16, String str3, String str4, int i17, Object obj) {
        if ((i17 & 8) != 0) {
            i16 = 0;
        }
        a(a0Var, str, str2, i16, (i17 & 16) != 0 ? null : str3, (i17 & 32) != 0 ? null : str4);
    }
}
