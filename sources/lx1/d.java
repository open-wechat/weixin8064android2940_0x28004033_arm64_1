package lx1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.w1;

/* loaded from: classes14.dex */
public final class d extends a {
    public final w1 a() {
        byte[] bArrA = gx1.c.a("hell_aty_action_mmkv_key");
        if (bArrA == null || bArrA.length <= 0) {
            return null;
        }
        w1 w1Var = new w1();
        try {
            w1Var.parseFrom(bArrA);
            return w1Var;
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.ActivityDao_MMKV", e16, "HellhoundDao _doRead parse", new Object[0]);
            return null;
        }
    }

    public final void b(w1 w1Var) {
        try {
            gx1.c.d("hell_aty_action_mmkv_key", w1Var.toByteArray());
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.ActivityDao_MMKV", e16, "HellhoundDao writeBack", new Object[0]);
        }
    }
}
