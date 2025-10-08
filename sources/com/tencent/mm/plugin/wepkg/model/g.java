package com.tencent.mm.plugin.wepkg.model;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;

@ve0.a
/* loaded from: classes6.dex */
class g implements com.tencent.mm.ipcinvoker.k0 {
    private g() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        WepkgVersion wepkgVersion;
        IPCString iPCString = (IPCString) obj;
        String str = null;
        if (iPCString == null) {
            return null;
        }
        String str2 = iPCString.f64406d;
        Map map = cm4.s.f25336a;
        String strA = "";
        if (!x8.K0(str2)) {
            String strC = cm4.b.c();
            if (strC == null) {
                strC = "";
            }
            if (str2.equals(strC)) {
                strA = cm4.b.a();
            } else if (str2.equals("jscore_lib")) {
                cm4.x xVar = cm4.h.f25327b;
                if (xVar != null) {
                    WepkgVersion wepkgVersion2 = xVar.f25350f;
                    str = wepkgVersion2 != null ? wepkgVersion2.f178160f : "";
                }
                strA = str;
            } else {
                s sVar = (s) ((HashMap) cm4.s.f25336a).get(str2);
                if (sVar != null && (wepkgVersion = sVar.f178246d) != null) {
                    strA = wepkgVersion.f178160f;
                }
            }
        }
        m2.j("MicroMsg.Wepkg.CleanWepkgMgr", "pkgid:%s used_version:%s", str2, strA);
        Bundle bundle = new Bundle();
        bundle.putString("used_wepkg_version", strA);
        return bundle;
    }
}
