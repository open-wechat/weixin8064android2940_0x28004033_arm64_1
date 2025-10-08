package cy1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import wq4.ap5;

/* loaded from: classes9.dex */
public abstract class g {
    public static ap5 a() {
        byte[] bArrA = gx1.c.a("mkv_k_hellsubascld");
        if (bArrA == null || bArrA.length <= 0) {
            m2.e("HABBYGE-MALI.HellSessionUBACloudConfigDao", "HellSessionUBACloudConfigDao read(): NULL", null);
            return null;
        }
        ap5 ap5Var = new ap5();
        try {
            ap5Var.parseFrom(bArrA);
            return ap5Var;
        } catch (IOException e16) {
            m2.n("HABBYGE-MALI.HellSessionUBACloudConfigDao", e16, "SessionUBACloudConfig read", new Object[0]);
            return null;
        }
    }
}
