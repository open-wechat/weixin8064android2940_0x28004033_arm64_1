package wf1;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.jni.utils.UtilsJni;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import r53.i3;
import rg0.j1;

/* loaded from: classes8.dex */
public class c implements so4.a {
    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        if (strArr.length <= 1) {
            return false;
        }
        m2.j("MicroMsg.AvatarCommand", "processCommand: %s", TextUtils.join(" ", strArr));
        if (strArr[1].equals("pull")) {
            if (strArr.length <= 2) {
                return false;
            }
            String str2 = strArr[2];
            String strH1 = ((u1) ((i3) j1.s(i3.class))).fa().g0(str2).h1();
            String str3 = vj0.b.D() + "/tencent/MicroMsg/avatar/";
            w6.v(str3);
            String strF = b1.da().f(strH1, false, false);
            w6.c(strF, str3 + str2 + "-s." + w6.o(strF));
            String strF2 = b1.da().f(strH1, true, false);
            w6.c(strF2, str3 + str2 + "-b." + w6.o(strF2));
            Context context2 = a3.f181960a;
            StringBuilder sb6 = new StringBuilder("pull to ");
            sb6.append(str3);
            co.a.makeText(context2, sb6.toString(), 0).show();
            return true;
        }
        if (strArr[1].equals("dump")) {
            if (strArr.length <= 2) {
                return false;
            }
            q0 q0VarQ0 = b1.ma().q0(((u1) ((i3) j1.s(i3.class))).fa().g0(strArr[2]).h1());
            m2.j("MicroMsg.AvatarCommand", "dump: %s, %s, %s, %s", q0VarQ0.c(), q0VarQ0.d(), Integer.valueOf(q0VarQ0.f66412c), Integer.valueOf(q0VarQ0.f66411b));
            return true;
        }
        if (strArr[1].equals("clean")) {
            if (strArr.length <= 2) {
                return false;
            }
            String strH12 = ((u1) ((i3) j1.s(i3.class))).fa().g0(strArr[2]).h1();
            b1.da().m(strH12, false);
            b1.da().m(strH12, true);
            return true;
        }
        if (strArr[1].equals("cleanAll")) {
            w6.f("wcf://avatar/");
            return true;
        }
        if (!strArr[1].equals("decrypt") || strArr.length <= 2) {
            return false;
        }
        String str4 = strArr[2];
        byte[] bArrDecryptAvatar = UtilsJni.DecryptAvatar(w6.O(str4, 0, -1));
        if (bArrDecryptAvatar == null) {
            co.a.makeText(a3.f181960a, "error", 0).show();
        } else {
            w6.T(str4 + ".d", bArrDecryptAvatar, 0, bArrDecryptAvatar.length);
        }
        return true;
    }
}
