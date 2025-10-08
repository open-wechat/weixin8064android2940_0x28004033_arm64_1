package com.tencent.mm.pluginsdk.ui.tools;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public abstract class n0 {
    public static void a() {
        rg0.j1.u().d().w(69121, "");
    }

    public static boolean b(String str) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppNewIconUtil", "markNew fail, appId is empty", null);
            return false;
        }
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        if (r2VarD == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppNewIconUtil", "markNew fail, cfgStg is null", null);
            return false;
        }
        m0 m0Var = new m0(null);
        m0Var.a((String) r2VarD.l(69121, null));
        if (!((ArrayList) m0Var.f181323a).contains(str)) {
            ((ArrayList) m0Var.f181323a).add(str);
        }
        r2VarD.w(69121, m0Var.b());
        return true;
    }

    public static boolean c(String str) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppNewIconUtil", "unmarkNew fail, appId is empty", null);
            return false;
        }
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        if (r2VarD == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppNewIconUtil", "unmarkNew fail, cfgStg is null", null);
            return false;
        }
        m0 m0Var = new m0(null);
        m0Var.a((String) r2VarD.l(69121, null));
        if (((ArrayList) m0Var.f181323a).contains(str)) {
            ((ArrayList) m0Var.f181323a).remove(str);
        }
        r2VarD.w(69121, m0Var.b());
        return true;
    }
}
