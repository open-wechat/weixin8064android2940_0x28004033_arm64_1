package pp2;

import com.tencent.mm.plugin.finder.storage.u40;
import nt0.kc;

/* loaded from: classes9.dex */
public interface a8 {
    static boolean f(a8 a8Var, b32.s1 ct5, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: replaceContactIngoreInteract");
        }
        boolean zS0 = true;
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        u40 u40Var = (u40) a8Var;
        u40Var.getClass();
        kotlin.jvm.internal.o.g(ct5, "ct");
        if (z16) {
            ct5.field_updateTime = kc.c();
        }
        b32.s1 s1VarX0 = u40Var.x0(ct5.O0());
        if (s1VarX0 == null) {
            long jG0 = u40Var.G0(ct5);
            ct5.systemRowid = jG0;
            if (jG0 <= 0) {
                zS0 = false;
            }
        } else {
            ct5.field_badgeInfoList = s1VarX0.field_badgeInfoList;
            ct5.field_interactionCount = s1VarX0.field_interactionCount;
            ct5.field_rewardTotalAmountInWecoin = s1VarX0.field_rewardTotalAmountInWecoin;
            zS0 = u40Var.S0(ct5);
        }
        if (zS0) {
            u40Var.O0(ct5);
            u40Var.doNotify("FinderMsgContactStorage", 4, ct5.O0());
        }
        return zS0;
    }
}
