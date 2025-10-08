package xx1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.iw2;

/* loaded from: classes14.dex */
public final class a {
    public final iw2 a() {
        byte[] bArrA = gx1.c.a("hell_fntbck_pter_mmkv_key");
        if (bArrA == null || bArrA.length <= 0) {
            return null;
        }
        iw2 iw2Var = new iw2();
        try {
            iw2Var.parseFrom(bArrA);
            return iw2Var;
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.FrontBackDao", e16, "_doReadFrontBack parse", new Object[0]);
            return null;
        }
    }

    public final void b(iw2 iw2Var) {
        try {
            gx1.c.d("hell_fntbck_pter_mmkv_key", iw2Var.toByteArray());
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.FrontBackDao", e16, "writeBackFrontBack", new Object[0]);
        }
    }
}
