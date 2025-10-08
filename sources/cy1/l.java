package cy1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import wq4.zo5;

/* loaded from: classes14.dex */
public final class l {
    public l(kotlin.jvm.internal.i iVar) {
    }

    public final zo5 a() {
        byte[] bArrA = gx1.c.a("mmkv_sionId_table_hell");
        if (bArrA != null) {
            if (!(bArrA.length == 0)) {
                zo5 zo5Var = new zo5();
                try {
                    zo5Var.parseFrom(bArrA);
                    return zo5Var;
                } catch (IOException e16) {
                    m2.n("HABBYGE-MALI.FuzzyMatchedBackup", e16, "SessionTable, _read: %s", e16.getMessage());
                }
            }
        }
        return null;
    }
}
