package nk1;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import rg0.j1;
import wq4.v86;

/* loaded from: classes8.dex */
public abstract class a {

    /* renamed from: a */
    public static v86 f312513a;

    public static v86 a() {
        v86 v86Var = f312513a;
        if (v86Var != null) {
            return v86Var;
        }
        String str = (String) j1.u().d().m(y2.USERINFO_BIZ_TIME_LINE_OFTEN_READ_STRING_SYNC, "");
        if (x8.K0(str)) {
            return null;
        }
        v86 v86Var2 = new v86();
        try {
            v86Var2.parseFrom(Base64.decode(str, 0));
            f312513a = v86Var2;
            return v86Var2;
        } catch (Exception e16) {
            m2.e("MicroMsg.BizTimeLineOftenReadHelper", "getOftenRead exp: %s", e16.getMessage());
            return null;
        }
    }

    public static void b(v86 v86Var) {
        f312513a = v86Var;
        try {
            j1.u().d().x(y2.USERINFO_BIZ_TIME_LINE_OFTEN_READ_STRING_SYNC, Base64.encodeToString(v86Var.toByteArray(), 0));
        } catch (Exception e16) {
            m2.e("MicroMsg.BizTimeLineOftenReadHelper", "resetOftenRead exp: %s", e16.getMessage());
            j1.u().d().x(y2.USERINFO_BIZ_TIME_LINE_OFTEN_READ_STRING_SYNC, "");
        }
    }
}
