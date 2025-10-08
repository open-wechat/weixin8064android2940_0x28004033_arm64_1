package jx1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.b2;

/* loaded from: classes14.dex */
public abstract class b {
    public static b2 a() {
        b2 b2Var;
        byte[] bArrA = gx1.c.a("hell_astackd_mmkv_key");
        if (bArrA == null || bArrA.length <= 0) {
            b2Var = null;
        } else {
            b2Var = new b2();
            try {
                b2Var.parseFrom(bArrA);
            } catch (Exception e16) {
                m2.n("HABBYGE-MALI.ActivityStackDao", e16, "ActivityStackDao read", new Object[0]);
            }
        }
        if (b2Var != null) {
            return b2Var;
        }
        b2 b2Var2 = new b2();
        b(b2Var2);
        return b2Var2;
    }

    public static void b(b2 b2Var) {
        byte[] byteArray;
        if (b2Var == null) {
            return;
        }
        try {
            byteArray = b2Var.toByteArray();
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.ActivityStackDao", e16, "ActivityStackDao write", new Object[0]);
            byteArray = null;
        }
        gx1.c.d("hell_astackd_mmkv_key", byteArray);
    }
}
