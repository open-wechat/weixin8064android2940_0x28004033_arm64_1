package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.Window;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class x9 {
    public x9(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "<this>");
        int requestedOrientation = activity.getRequestedOrientation();
        if (requestedOrientation != -1) {
            if (requestedOrientation != 1) {
                return false;
            }
        } else if (1 != activity.getResources().getConfiguration().orientation) {
            return false;
        }
        return true;
    }

    public final boolean b(AppBrandUI appBrandUI, w9 w9Var) {
        Class cls;
        Bitmap bitmapV1;
        String str = com.tencent.mm.app.z.f51272c;
        kotlin.jvm.internal.o.f(str, "getProcessName(...)");
        boolean z16 = false;
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            cls = AppBrandUIMoveTaskToBackStubUIMM.class;
        } else if (wk5.i0.l(str, ":appbrand4", false)) {
            cls = AppBrandUIMoveTaskToBackStubUI4.class;
        } else if (wk5.i0.l(str, ":appbrand3", false)) {
            cls = AppBrandUIMoveTaskToBackStubUI3.class;
        } else if (wk5.i0.l(str, ":appbrand2", false)) {
            cls = AppBrandUIMoveTaskToBackStubUI2.class;
        } else {
            if (!wk5.i0.l(str, ":appbrand1", false)) {
                if (wk5.i0.l(str, ":appbrand0", false)) {
                    cls = AppBrandUIMoveTaskToBackStubUI0.class;
                }
                return false;
            }
            cls = AppBrandUIMoveTaskToBackStubUI1.class;
        }
        com.tencent.mm.plugin.appbrand.xb xbVarH7 = appBrandUI.h7();
        AppBrandRuntime activeRuntime = xbVarH7 != null ? xbVarH7.getActiveRuntime() : null;
        com.tencent.mm.plugin.appbrand.k6 k6Var = activeRuntime instanceof com.tencent.mm.plugin.appbrand.k6 ? (com.tencent.mm.plugin.appbrand.k6) activeRuntime : null;
        if (k6Var != null && (bitmapV1 = k6Var.v1()) != null && !bitmapV1.isRecycled() && bitmapV1.getWidth() > 0 && bitmapV1.getHeight() > 0) {
            int iHashCode = appBrandUI.hashCode();
            AppBrandUIMoveTaskToBackStubUI.f84209i.put(iHashCode, bitmapV1);
            AppBrandUIMoveTaskToBackStubUI.f84210m.put(iHashCode, appBrandUI);
            Intent intentAddFlags = new Intent(appBrandUI, (Class<?>) cls).addFlags(268435456);
            Window window = appBrandUI.getWindow();
            if (window != null && window.getDecorView() != null && (window.getDecorView().getSystemUiVisibility() & 8192) != 0) {
                z16 = true;
            }
            intentAddFlags.putExtra("KEY_LIGHT_STATUS_BAR_BOOL", z16);
            intentAddFlags.putExtra("KEY_NAVIGATION_BAR_COLOR_INT", appBrandUI.getWindow().getNavigationBarColor());
            intentAddFlags.putExtra("KEY_FULLSCREEN_BOOL", ma.j(appBrandUI));
            intentAddFlags.putExtra("KEY_REQUESTED_ORIENTATION_INT", appBrandUI.getRequestedOrientation());
            intentAddFlags.putExtra("KEY_ACTIVITY_HASH_INT", iHashCode);
            intentAddFlags.putExtra("KEY_WORKAROUND_SCENE", w9Var.ordinal());
            appBrandUI.y7(intentAddFlags, -1, null);
            return true;
        }
        return false;
    }
}
