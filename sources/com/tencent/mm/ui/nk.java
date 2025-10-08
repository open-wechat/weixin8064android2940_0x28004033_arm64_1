package com.tencent.mm.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public abstract class nk {

    /* renamed from: a, reason: collision with root package name */
    public static int f196264a;

    public static int a(Context context) throws Resources.NotFoundException {
        int height = 0;
        if (context == null) {
            kk.f("WeUIToolHelper", "[getActionBarHeight] context is null!", new Object[0]);
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.f36437ax);
        if (context instanceof AppCompatActivity) {
            AppCompatActivity appCompatActivity = (AppCompatActivity) context;
            if (appCompatActivity.getSupportActionBar() != null) {
                height = appCompatActivity.getSupportActionBar().l();
            }
        } else if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.getActionBar() != null) {
                height = activity.getActionBar().getHeight();
            }
        }
        if (height <= 0) {
            height = dimensionPixelSize;
        }
        kk.c("WeUIToolHelper", "[getActionBarHeight] real:%s defaultVal:%s", Integer.valueOf(height), Integer.valueOf(dimensionPixelSize));
        return height;
    }

    public static Point b(Context context) {
        Rect bounds;
        Point point = new Point();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                bounds = windowManager.getCurrentWindowMetrics().getBounds();
            } catch (RuntimeException e16) {
                kk.d("WeUIToolHelper", e16, "getDisplayRealSize RuntimeException", new Object[0]);
                bounds = null;
            }
            if (bounds != null) {
                point.x = bounds.width();
                point.y = bounds.height();
            } else {
                defaultDisplay.getRealSize(point);
            }
        } else {
            defaultDisplay.getRealSize(point);
        }
        return point;
    }

    public static int c(Context context) {
        if (!f(context)) {
            return 0;
        }
        int identifier = Resources.getSystem().getIdentifier("navigation_bar_height", "dimen", Platform.ANDROID);
        int dimensionPixelSize = identifier > 0 ? Resources.getSystem().getDimensionPixelSize(identifier) : 0;
        int iG = g(context);
        return (iG == 0 || iG >= dimensionPixelSize) ? dimensionPixelSize : iG;
    }

    public static int d(Activity activity) {
        try {
            int height = activity.getWindow().getDecorView().getHeight();
            int iH = h(activity);
            DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i16 = displayMetrics.heightPixels;
            int i17 = (height - iH) - i16;
            kk.c("WeUIToolHelper", "[getNavigationBarHeightV2] decorViewHeight:%s statusBarHeight:%s displayMetricsHeight:%s finallyHeight:%s", Integer.valueOf(height), Integer.valueOf(iH), Integer.valueOf(i16), Integer.valueOf(i17));
            if (i17 >= 0) {
                f196264a = i17;
            }
            return f196264a;
        } catch (Exception e16) {
            kk.f("WeUIToolHelper", "getNavigationBarHeightV2 fail: " + e16.getMessage(), new Object[0]);
            return f196264a;
        }
    }

    public static int e(Context context) {
        int identifier = Resources.getSystem().getIdentifier("navigation_bar_height", "dimen", Platform.ANDROID);
        int dimensionPixelSize = identifier > 0 ? Resources.getSystem().getDimensionPixelSize(identifier) : 0;
        int iG = g(context);
        return (iG == 0 || iG >= dimensionPixelSize) ? dimensionPixelSize : iG;
    }

    public static boolean f(Context context) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.getWindow() != null && (activity.getWindow().getAttributes().flags & 512) == 512) {
                return false;
            }
        }
        return g(context) > 0;
    }

    public static int g(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        Point pointB = b(context);
        int iMax = Math.max(point.y, point.x);
        if (context.getResources().getConfiguration().orientation == 1) {
            iMax = point.y;
        }
        int iMax2 = Math.max(pointB.y, pointB.x);
        Rect rect = new Rect();
        if (context instanceof Activity) {
            ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            iMax = Math.max(rect.bottom, rect.right);
            if (context.getResources().getConfiguration().orientation == 1) {
                iMax = rect.bottom;
            }
        }
        return iMax2 - iMax;
    }

    public static int h(Context context) {
        return i(context, lk.a(context, 25));
    }

    public static int i(Context context, int i16) throws Resources.NotFoundException, ClassNotFoundException {
        int iK = k(context, i16);
        if (iK <= 0) {
            if (iK > 0) {
                return iK;
            }
            kk.c("WeUIToolHelper", "[getStatusBarHeight] return default!!!", new Object[0]);
            return i16;
        }
        if (!(context instanceof Activity)) {
            return iK;
        }
        Activity activity = (Activity) context;
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        if (displayMetrics == null || rect.height() <= 0) {
            return iK;
        }
        int iHeight = displayMetrics.heightPixels - rect.height();
        kk.c("WeUIToolHelper", "[fixStatusBarHeight] new statusBar:%s ", Integer.valueOf(iHeight));
        if (iHeight == 0) {
            iHeight = rect.top;
            kk.c("WeUIToolHelper", "[fixStatusBarHeight] new DisplayFrameTop:%s ", Integer.valueOf(iHeight));
        }
        if (iHeight <= iK || iHeight - iK >= 100) {
            return iK;
        }
        kk.c("WeUIToolHelper", "[fixStatusBarHeight] return new statusBar:%s ", Integer.valueOf(iHeight));
        return iHeight;
    }

    public static int j(Context context) {
        return k(context, lk.a(context, 25));
    }

    public static int k(Context context, int i16) throws Resources.NotFoundException, ClassNotFoundException {
        int iIntValue;
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            String string = cls.getField("status_bar_height").get(e2.f195423a.a(cls)).toString();
            boolean z16 = ok.f196327a;
            if (string != null) {
                try {
                } catch (NumberFormatException e16) {
                    kk.d("WeUIUtil", e16, "", new Object[0]);
                }
                if (string.length() <= 0) {
                    iIntValue = 0;
                    i16 = context.getResources().getDimensionPixelSize(iIntValue);
                } else {
                    iIntValue = Integer.decode(string).intValue();
                    i16 = context.getResources().getDimensionPixelSize(iIntValue);
                }
            } else {
                iIntValue = 0;
                i16 = context.getResources().getDimensionPixelSize(iIntValue);
            }
        } catch (Exception e17) {
            kk.f("WeUIToolHelper", "getStatusBarHeightFromSysR by R$dimen fail: " + e17.getMessage(), new Object[0]);
            try {
                i16 = context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", Platform.ANDROID));
            } catch (Exception e18) {
                kk.f("WeUIToolHelper", "getStatusBarHeightFromSysR by identifier fail: " + e18.getMessage(), new Object[0]);
            }
        }
        kk.c("WeUIToolHelper", "[getStatusBarHeightFromSysR] :%s ", Integer.valueOf(i16));
        return i16;
    }

    public static int l(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
    }

    public static boolean m(Context context) {
        return ((context instanceof Activity) && (((Activity) context).getWindow().getAttributes().flags & 1024) == 1024) ? false : true;
    }
}
