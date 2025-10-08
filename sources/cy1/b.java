package cy1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import wq4.ko5;

/* loaded from: classes14.dex */
public abstract class b {
    public static synchronized ko5 a() {
        byte[] bArrA = gx1.c.a("mkv_k_hellsscld");
        if (bArrA != null && bArrA.length > 0) {
            ko5 ko5Var = new ko5();
            try {
                ko5Var.parseFrom(bArrA);
                return ko5Var;
            } catch (IOException e16) {
                m2.n("HABBYGE-MALI.HellSessionCloudConfigDao", e16, "SessionConfigCloud read", new Object[0]);
                return null;
            }
        }
        m2.e("HABBYGE-MALI.HellSessionCloudConfigDao", "HellSessionCloudConfigDao read(): NULL", null);
        return null;
    }

    public static synchronized void b(ko5 ko5Var) {
        try {
            gx1.c.d("mkv_k_hellsscld", ko5Var.toByteArray());
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellSessionCloudConfigDao", e16, "HellSessionCloudConfigDao writeBack", new Object[0]);
        }
    }
}
