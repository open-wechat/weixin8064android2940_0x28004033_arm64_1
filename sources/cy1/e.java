package cy1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.so5;

/* loaded from: classes14.dex */
public abstract class e {
    public static so5 a() {
        byte[] bArrA = gx1.c.a("mkv_k_hellsionpgcldc");
        if (bArrA == null || bArrA.length <= 0) {
            m2.e("HABBYGE-MALI.HellSessionPageCloudConfigDao", "HellSessionPageCloudConfigDao read(): NULL", null);
            return null;
        }
        so5 so5Var = new so5();
        try {
            so5Var.parseFrom(bArrA);
            return so5Var;
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellSessionPageCloudConfigDao", e16, "HellSessionPageCloudConfigDao read", new Object[0]);
            return null;
        }
    }
}
