package w55;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;

/* loaded from: classes6.dex */
public abstract class g {
    public static void a(String str) {
        r6[] r6VarArrE;
        m2.j("MicroMsg.MMPhotoEditUtil", "[deleteDirAllFile] dir:%s", str);
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.m() || (r6VarArrE = r6Var.E()) == null) {
            return;
        }
        for (r6 r6Var2 : r6VarArrE) {
            if (r6Var2.x() && !x8.K0(r6Var2.getName()) && r6Var2.getName().startsWith("wx_photo_edit_")) {
                r6Var2.l();
            }
        }
    }

    public static int b(float f16) {
        return (int) ((f16 * a3.f181960a.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
