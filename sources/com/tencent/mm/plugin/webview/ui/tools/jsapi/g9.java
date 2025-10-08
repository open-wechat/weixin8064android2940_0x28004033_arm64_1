package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class g9 {
    public static String a(gj4.y2 y2Var, String str) {
        Map map = y2Var.f247563h;
        return (map == null || !((HashMap) map).containsKey(str)) ? "" : String.valueOf(((HashMap) y2Var.f247563h).get(str));
    }

    public static String b(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return "";
        }
        try {
            String strA = eo.r0.a(str);
            return strA == null ? "" : strA;
        } catch (Exception unused) {
            return "";
        }
    }
}
