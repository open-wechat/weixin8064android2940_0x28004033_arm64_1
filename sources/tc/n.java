package tc;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import com.eclipsesource.mmv8.Platform;

/* loaded from: classes8.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static String f363437a;

    /* renamed from: b, reason: collision with root package name */
    public static String f363438b;

    public static String a(String str) {
        return (f(str) || str.contains("huawei") || str.contains("honor")) ? "navigationbar_is_min" : (str.contains("xiaomi") || str.contains("redmi")) ? "force_fsg_nav_bar" : str.contains("vivo") ? "navigation_gesture_on" : str.contains("oppo") ? "hide_navigationbar_enable" : str.contains("samsung") ? "navigationbar_hide_bar_enabled" : str.contains("nokia") ? Build.VERSION.SDK_INT < 28 ? "navigation_bar_can_hiden" : "swipe_up_to_switch_apps_enabled" : "navigationbar_is_min";
    }

    public static int b(Context context, int i16) {
        if (!c(context)) {
            return 0;
        }
        int identifier = Resources.getSystem().getIdentifier("navigation_bar_height", "dimen", Platform.ANDROID);
        int dimensionPixelSize = identifier > 0 ? Resources.getSystem().getDimensionPixelSize(identifier) : 0;
        int iD = d(context);
        if (i16 < 0 || iD <= i16 || iD <= 200) {
            i16 = iD;
        } else if (i16 < dimensionPixelSize) {
            dimensionPixelSize = i16;
        }
        return (i16 == 0 || i16 >= dimensionPixelSize) ? dimensionPixelSize : i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(android.content.Context r4) {
        /*
            r0 = 1
            r1 = 0
            java.lang.String r2 = tc.n.f363437a     // Catch: java.lang.Exception -> L72
            boolean r2 = f(r2)     // Catch: java.lang.Exception -> L72
            if (r2 == 0) goto Le
            java.lang.String r2 = android.os.Build.BRAND     // Catch: java.lang.Exception -> L72
            tc.n.f363437a = r2     // Catch: java.lang.Exception -> L72
        Le:
            java.lang.String r2 = tc.n.f363438b     // Catch: java.lang.Exception -> L72
            boolean r2 = f(r2)     // Catch: java.lang.Exception -> L72
            if (r2 == 0) goto L1a
            java.lang.String r2 = android.os.Build.MODEL     // Catch: java.lang.Exception -> L72
            tc.n.f363438b = r2     // Catch: java.lang.Exception -> L72
        L1a:
            java.lang.String r2 = tc.n.f363437a     // Catch: java.lang.Exception -> L72
            boolean r2 = f(r2)     // Catch: java.lang.Exception -> L72
            if (r2 != 0) goto L2a
            java.lang.String r2 = tc.n.f363437a     // Catch: java.lang.Exception -> L72
            java.lang.String r2 = r2.toLowerCase()     // Catch: java.lang.Exception -> L72
            tc.n.f363437a = r2     // Catch: java.lang.Exception -> L72
        L2a:
            java.lang.String r2 = tc.n.f363438b     // Catch: java.lang.Exception -> L72
            boolean r2 = f(r2)     // Catch: java.lang.Exception -> L72
            if (r2 != 0) goto L3a
            java.lang.String r2 = tc.n.f363438b     // Catch: java.lang.Exception -> L72
            java.lang.String r2 = r2.toLowerCase()     // Catch: java.lang.Exception -> L72
            tc.n.f363438b = r2     // Catch: java.lang.Exception -> L72
        L3a:
            java.lang.String r2 = tc.n.f363437a     // Catch: java.lang.Exception -> L72
            boolean r2 = f(r2)     // Catch: java.lang.Exception -> L72
            if (r2 != 0) goto L72
            java.lang.String r2 = tc.n.f363437a     // Catch: java.lang.Exception -> L72
            java.lang.String r3 = "huawei"
            boolean r2 = r2.contains(r3)     // Catch: java.lang.Exception -> L72
            if (r2 != 0) goto L56
            java.lang.String r2 = tc.n.f363437a     // Catch: java.lang.Exception -> L72
            java.lang.String r3 = "honor"
            boolean r2 = r2.contains(r3)     // Catch: java.lang.Exception -> L72
            if (r2 == 0) goto L72
        L56:
            java.lang.String r2 = tc.n.f363438b     // Catch: java.lang.Exception -> L72
            java.lang.String r3 = "lio-an00m"
            boolean r2 = r2.contains(r3)     // Catch: java.lang.Exception -> L72
            if (r2 == 0) goto L72
            android.content.ContentResolver r2 = r4.getContentResolver()     // Catch: java.lang.Exception -> L72
            java.lang.String r3 = tc.n.f363437a     // Catch: java.lang.Exception -> L72
            java.lang.String r3 = a(r3)     // Catch: java.lang.Exception -> L72
            int r2 = android.provider.Settings.Global.getInt(r2, r3, r1)     // Catch: java.lang.Exception -> L72
            if (r2 == 0) goto L72
            r2 = r0
            goto L73
        L72:
            r2 = r1
        L73:
            if (r2 == 0) goto L76
            return r1
        L76:
            boolean r2 = r4 instanceof android.app.Activity
            if (r2 == 0) goto L82
            r2 = r4
            android.app.Activity r2 = (android.app.Activity) r2
            boolean r2 = r2.isInMultiWindowMode()
            goto L83
        L82:
            r2 = r1
        L83:
            if (r2 == 0) goto L8f
            java.lang.String r4 = "isInMultiWindowMode"
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.String r2 = "WeUIToolHelper"
            rc.c.c(r2, r4, r0)
            return r1
        L8f:
            int r4 = d(r4)
            if (r4 <= 0) goto L96
            goto L97
        L96:
            r0 = r1
        L97:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tc.n.c(android.content.Context):boolean");
    }

    public static int d(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        boolean z16 = context.getResources().getConfiguration().orientation == 1;
        Point point2 = new Point();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealSize(point2);
        int iMax = Math.max(point.y, point.x);
        if (z16) {
            iMax = point.y;
        }
        int iMax2 = Math.max(point2.y, point2.x);
        if (z16) {
            iMax2 = point2.y;
        }
        Rect rect = new Rect();
        if (context instanceof Activity) {
            ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            int iMax3 = Math.max(rect.bottom, rect.right);
            if (z16) {
                iMax3 = rect.bottom;
            }
            iMax = iMax3;
            if (point2.x > point.x * 1.7d) {
                iMax2 = point.y;
            }
        }
        if (iMax2 > iMax) {
            return iMax2 - iMax;
        }
        return 0;
    }

    public static int e(Context context) throws IllegalAccessException, Resources.NotFoundException, InstantiationException, ClassNotFoundException {
        int iIntValue;
        if (context != null && m.f363436a < 0.0f) {
            m.f363436a = context.getResources().getDisplayMetrics().density;
        }
        int iRound = Math.round(m.f363436a * 25);
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            String string = cls.getField("status_bar_height").get(cls.newInstance()).toString();
            if (string == null) {
                iIntValue = 0;
                iRound = context.getResources().getDimensionPixelSize(iIntValue);
            } else if (string.length() <= 0) {
                iIntValue = 0;
                iRound = context.getResources().getDimensionPixelSize(iIntValue);
            } else {
                iIntValue = Integer.decode(string).intValue();
                iRound = context.getResources().getDimensionPixelSize(iIntValue);
            }
        } catch (Exception unused) {
        }
        rc.c.c("WeUIToolHelper", "[getStatusBarHeightFromSysR] :%s ", Integer.valueOf(iRound));
        return iRound;
    }

    public static boolean f(String str) {
        return str == null || str.length() <= 0;
    }
}
