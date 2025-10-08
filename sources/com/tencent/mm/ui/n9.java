package com.tencent.mm.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.eclipsesource.mmv8.Platform;

/* loaded from: classes8.dex */
public abstract class n9 {
    public static int a(Context context) {
        int i16;
        int identifier;
        if (context != null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager == null) {
                com.tencent.mm.sdk.platformtools.m2.e("Luggage.LuggageUIHelper", "getRealBottomHeight, get NULL windowManager", null);
                i16 = 0;
            } else {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealSize(point2);
                int iMax = Math.max(point.y, point.x);
                int iMax2 = Math.max(point2.y, point2.x);
                Rect rect = new Rect();
                if (context instanceof Activity) {
                    ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                    iMax = Math.max(rect.bottom - rect.top, rect.right - rect.left);
                }
                i16 = iMax2 - iMax;
            }
        } else {
            i16 = 0;
        }
        if (!(i16 > 0) || (identifier = Resources.getSystem().getIdentifier("navigation_bar_height", "dimen", Platform.ANDROID)) <= 0) {
            return 0;
        }
        return Resources.getSystem().getDimensionPixelSize(identifier);
    }

    public static int b(Context context) {
        return eo.j0.a(context, 25);
    }

    public static boolean c(Window window, boolean z16) {
        if (window == null || window.getDecorView() == null) {
            return false;
        }
        qt4.d.f();
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z16 ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
        return true;
    }

    public static void d(Context context) {
        if (context instanceof Activity) {
            e(((Activity) context).getWindow());
        }
    }

    public static void e(Window window) {
        if (window == null) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
    }

    public static void f(Activity activity, int i16) {
        if (activity == null) {
            return;
        }
        try {
            if (activity.getWindow() == null) {
                return;
            }
            activity.getWindow().addFlags(Integer.MIN_VALUE);
            activity.getWindow().setStatusBarColor(i16);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("Luggage.LuggageUIHelper", th6, "", new Object[0]);
        }
    }
}
