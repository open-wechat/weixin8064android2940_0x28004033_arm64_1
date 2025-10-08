package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import com.eclipsesource.mmv8.Platform;

/* loaded from: classes4.dex */
public final class x3 {
    public x3(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (Build.VERSION.SDK_INT > 28) {
            try {
                Object objInvoke = Class.forName("android.view.WindowManagerGlobal").getMethod("getWindowManagerService", new Class[0]).invoke(null, new Object[0]);
                Class<?> cls = objInvoke.getClass();
                Class<?> cls2 = Integer.TYPE;
                kotlin.jvm.internal.o.d(cls2);
                Object objInvoke2 = cls.getMethod("hasNavigationBar", cls2).invoke(objInvoke, context.getClass().getMethod("getDisplayId", new Class[0]).invoke(context, new Object[0]));
                kotlin.jvm.internal.o.e(objInvoke2, "null cannot be cast to non-null type kotlin.Boolean");
                return ((Boolean) objInvoke2).booleanValue();
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewBottomNavigatorHelper", "checkDeviceHasNavigationBar Q ex:%s", th6.getMessage());
            }
        } else {
            try {
                Object objInvoke3 = Class.forName("android.view.WindowManagerGlobal").getMethod("getWindowManagerService", new Class[0]).invoke(null, new Object[0]);
                Object objInvoke4 = objInvoke3.getClass().getMethod("hasNavigationBar", new Class[0]).invoke(objInvoke3, new Object[0]);
                kotlin.jvm.internal.o.e(objInvoke4, "null cannot be cast to non-null type kotlin.Boolean");
                return ((Boolean) objInvoke4).booleanValue();
            } catch (Throwable th7) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewBottomNavigatorHelper", "checkDeviceHasNavigationBar ex:%s", th7.getMessage());
            }
        }
        return false;
    }

    public final boolean b(Context context) {
        String str;
        kotlin.jvm.internal.o.g(context, "context");
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", Platform.ANDROID);
        boolean z16 = identifier > 0 ? resources.getBoolean(identifier) : false;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Object objInvoke = cls.getMethod("get", String.class).invoke(cls, "qemu.hw.mainkeys");
            kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type kotlin.String");
            str = (String) objInvoke;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewBottomNavigatorHelper", "hasNavigationBar ex:%s", th6.getMessage());
        }
        if (kotlin.jvm.internal.o.b("1", str)) {
            return false;
        }
        if (kotlin.jvm.internal.o.b("0", str)) {
            return true;
        }
        return z16;
    }
}
