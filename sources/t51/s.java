package t51;

import bv4.w;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import yr.a4;
import yr.b4;

@cv4.b
/* loaded from: classes8.dex */
public final class s extends w implements b4 {
    public void aa(String str, a4 a4Var) {
        if ((str == null || str.length() == 0) || a4Var == null) {
            return;
        }
        r rVar = r.f361573a;
        r.f361574b.d(str, a4Var);
    }

    public void da(String str, String str2) {
        f0 f0Var;
        f0 f0Var2;
        if (str == null || str.length() == 0) {
            return;
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        m2.j("MicroMsg.NativeToWxa", "onNativePostData, appId:" + str + ", data:" + str2, null);
        if (a3.q()) {
            m2.j("MicroMsg.NativeToWxa", "onNativePostData, in main process", null);
            s0.f83978h.a().N(str, new n(str, str2));
            return;
        }
        k6 k6VarB = com.tencent.mm.plugin.appbrand.l.b(str);
        if (k6VarB != null) {
            m2.j("MicroMsg.NativeToWxa", "onNativePostData, in appbrand process, get runtime success", null);
            t8 t8VarG0 = k6VarB.g0();
            f0Var = f0.f319900a;
            if (t8VarG0 != null) {
                k6VarB.e1(new o(str2, t8VarG0));
                f0Var2 = f0Var;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                m2.s("MicroMsg.NativeToWxa", "onNativePostData, in appbrand process, runtime service is null", null);
            }
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s("MicroMsg.NativeToWxa", "onNativePostData, in appbrand process, get runtime failed", null);
        }
    }

    public void fa(String str, a4 a4Var) {
        if ((str == null || str.length() == 0) || a4Var == null) {
            return;
        }
        r rVar = r.f361573a;
        r.f361574b.e(str, a4Var);
    }
}
