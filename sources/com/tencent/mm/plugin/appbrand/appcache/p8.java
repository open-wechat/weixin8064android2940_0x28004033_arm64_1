package com.tencent.mm.plugin.appbrand.appcache;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class p8 {
    public p8(kotlin.jvm.internal.i iVar) {
    }

    public static final boolean a(p8 p8Var, x8 x8Var) {
        p8Var.getClass();
        if (x8Var == null) {
            return false;
        }
        String str = x8Var.field_appId;
        if (str == null || str.length() == 0) {
            return false;
        }
        String str2 = x8Var.field_versionDesc;
        return !(str2 == null || str2.length() == 0);
    }

    public static String b(p8 p8Var, x8 x8Var, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        p8Var.getClass();
        if (x8Var == null) {
            return "(null)";
        }
        ArrayList arrayListD = ph5.c0.d("appId:" + x8Var.field_appId, "versionType:" + x8Var.field_debugType, "versionDesc:" + x8Var.field_versionDesc);
        if (z16) {
            String str = x8Var.field_pkgPath;
            if (str == null) {
                str = "";
            }
            arrayListD.add("filePath:".concat(str));
        }
        return ph5.n0.e0(arrayListD, ", ", "(", ")", 0, null, null, 56, null);
    }
}
