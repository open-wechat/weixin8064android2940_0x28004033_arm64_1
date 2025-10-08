package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;

/* loaded from: classes8.dex */
public abstract class ma extends com.tencent.mm.ui.n9 {
    public static void g(Context context, boolean z16) {
        Activity activityA = mt4.a.a(context);
        if (activityA == null || activityA.getWindow() == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandUIUtil", "configFullScreen with context(%s), get NULL activity", context);
        } else {
            h(activityA.getWindow(), z16, false);
        }
    }

    public static void h(Window window, boolean z16, boolean z17) {
        if (!z16) {
            window.getDecorView().setSystemUiVisibility(i(window, false));
            window.getDecorView().setOnSystemUiVisibilityChangeListener(null);
            try {
                window.clearFlags(1024);
                return;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandUIUtil", e16, "[CAUGHT CRASH]", new Object[0]);
                return;
            }
        }
        window.getDecorView().setSystemUiVisibility(i(window, true));
        window.getDecorView().setOnSystemUiVisibilityChangeListener(new la(z16, z17, window));
        window.addFlags(1024);
        if (!z17 || Build.VERSION.SDK_INT < 28) {
            return;
        }
        window.getAttributes().layoutInDisplayCutoutMode = 1;
        window.setAttributes(window.getAttributes());
    }

    public static int i(Window window, boolean z16) {
        int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
        int i16 = z16 ? systemUiVisibility | 1024 | 256 | 512 | 2 | 4 | 4096 : systemUiVisibility & (-1025) & (-257) & (-513) & (-3) & (-5) & (-4097);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUIUtil", "hy: setting ui visibility: %d", Integer.valueOf(i16));
        return i16;
    }

    public static boolean j(Context context) {
        Activity activityA = mt4.a.a(context);
        if (activityA == null) {
            return false;
        }
        try {
            return (activityA.getWindow().getAttributes().flags & 1024) == 1024;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean k(View view) {
        Activity activityA;
        return (view == null || (activityA = mt4.a.a(view.getContext())) == null || !activityA.isInMultiWindowMode()) ? false : true;
    }
}
