package cy1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import wq4.wo5;

/* loaded from: classes13.dex */
public final class j {
    public j(kotlin.jvm.internal.i iVar) {
    }

    public final wo5 a() {
        byte[] bArrA = gx1.c.a("mmkv_sionpairD_table_hell");
        if (bArrA != null) {
            if (!(bArrA.length == 0)) {
                wo5 wo5Var = new wo5();
                try {
                    wo5Var.parseFrom(bArrA);
                    return wo5Var;
                } catch (IOException e16) {
                    m2.n("HABBYGE-MALI.SessionPairDao", e16, "SessionPair, _read: %s", e16.getMessage());
                }
            }
        }
        return null;
    }

    public final void b(wo5 wo5Var) {
        if (wo5Var == null) {
            return;
        }
        try {
            byte[] byteArray = wo5Var.toByteArray();
            if (byteArray == null) {
                return;
            }
            gx1.c.d("mmkv_sionpairD_table_hell", byteArray);
        } catch (IOException e16) {
            m2.n("HABBYGE-MALI.SessionPairDao", e16, "SessionPair, _write: %s", e16.getMessage());
        }
    }
}
