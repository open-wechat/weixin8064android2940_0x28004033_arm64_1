package hy1;

import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ou2;

/* loaded from: classes14.dex */
public abstract class d {
    public static ou2 a() {
        byte[] bArrA = gx1.c.a("mmkv_key_hell_floatS");
        if (bArrA != null && bArrA.length > 0) {
            ou2 ou2Var = new ou2();
            try {
                ou2Var.parseFrom(bArrA);
                return ou2Var;
            } catch (Exception e16) {
                m2.n("HABBYGE-MALI.FloatSessionDao", e16, "FloatSessionDao._read: %s", e16.getMessage());
            }
        }
        return null;
    }

    public static void b(ou2 ou2Var) {
        if (ou2Var == null) {
            return;
        }
        try {
            gx1.c.d("mmkv_key_hell_floatS", ou2Var.toByteArray());
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.FloatSessionDao", e16, "FloatSessionDao._writeBack: %s", e16.getMessage());
        }
    }

    public static Pair c() {
        ou2 ou2VarA = a();
        if (ou2VarA == null) {
            return null;
        }
        return Pair.create(Integer.valueOf(ou2VarA.f406808f), Integer.valueOf(ou2VarA.f406809g));
    }

    public static void d(int i16, int i17) {
        ou2 ou2VarA = a();
        if (ou2VarA == null) {
            ou2VarA = new ou2();
        }
        if (i16 != -1) {
            ou2VarA.f406808f = i16;
        }
        if (i17 != -1) {
            ou2VarA.f406809g = i17;
        }
        b(ou2VarA);
    }
}
