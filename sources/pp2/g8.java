package pp2;

import wq4.l92;
import wq4.va2;

/* loaded from: classes.dex */
public interface g8 {
    static void a(g8 g8Var, String finderUserName, boolean z16, Long l16, String str, xa xaVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: modBlockPoster");
        }
        Long l17 = (i16 & 4) != 0 ? null : l16;
        String str2 = (i16 & 8) != 0 ? null : str;
        ((b32.r) g8Var).getClass();
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        k32.d dVar = k32.d.f285992e;
        dVar.getClass();
        l92 l92Var = new l92();
        l92Var.set(1, Integer.valueOf(z16 ? 1 : 0));
        l92Var.set(0, finderUserName);
        if (l17 != null) {
            l92Var.set(2, Long.valueOf(l17.longValue()));
        }
        k32.u0.r(dVar, l92Var, xaVar, false, false, l17, str2, 12, null);
    }

    static void b(g8 g8Var, boolean z16, int i16, xa xaVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: modifyWxPersonalizedSetting");
        }
        if ((i17 & 4) != 0) {
            xaVar = null;
        }
        ((b32.r) g8Var).getClass();
        k32.q qVar = k32.q.f286040e;
        qVar.getClass();
        va2 va2Var = new va2();
        va2Var.set(0, Integer.valueOf(z16 ? 1 : 0));
        va2Var.set(1, Integer.valueOf(i16));
        k32.u0.r(qVar, va2Var, xaVar, false, false, null, null, 60, null);
    }
}
