package e55;

import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.chatting.component.ug;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import hx4.m1;

/* loaded from: classes7.dex */
public abstract class i {
    public static boolean a(String str, Bundle bundle, d55.d dVar) {
        Uri uri;
        if (!x8.D0(str, "com.sogou.inputmethod.exp.commit") || bundle == null || (uri = (Uri) bundle.getParcelable("EXP_PATH_URI")) == null || dVar == null) {
            return false;
        }
        ug ugVar = (ug) ((m1) ((com.tencent.mm.pluginsdk.ui.chat.o0) dVar).f180149a.D2.a().f315255c.a(m1.class));
        ugVar.getClass();
        z7 z7Var = new z7(uri);
        String str2 = z7Var.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7Var = new z7(z7Var.f199963d, z7Var.f199964e, strK, z7Var.f199966g, z7Var.f199967h);
            }
        }
        return ugVar.l0(z7Var.toString()).f187051a;
    }
}
