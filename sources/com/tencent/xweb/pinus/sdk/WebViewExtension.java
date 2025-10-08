package com.tencent.xweb.pinus.sdk;

import gg5.u0;
import java.util.List;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class WebViewExtension {
    private static final String TAG = "WebViewExtension";

    public static int getHostByName(String str, List<String> list) {
        u0 u0Var = XWalkEnvironment.f321781o;
        if (u0Var == null) {
            return 0;
        }
        Object objA = u0Var.a("getHostByName", str, list);
        if (objA instanceof Integer) {
            return ((Integer) objA).intValue();
        }
        return 0;
    }

    public static int getHostByNameFromHttp(String str, List<String> list) {
        u0 u0Var = XWalkEnvironment.f321781o;
        if (u0Var == null) {
            return 0;
        }
        Object objA = u0Var.a("getHostByNameFromHttp", str, list);
        if (objA instanceof Integer) {
            return ((Integer) objA).intValue();
        }
        return 0;
    }

    public static Object onMiscCallBack(String str, Object... objArr) {
        u0 u0Var = XWalkEnvironment.f321781o;
        if (u0Var != null) {
            return u0Var.a(str, objArr);
        }
        return null;
    }
}
