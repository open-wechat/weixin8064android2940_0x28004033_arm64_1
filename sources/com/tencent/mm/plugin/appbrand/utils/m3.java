package com.tencent.mm.plugin.appbrand.utils;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;

/* loaded from: classes8.dex */
public abstract class m3 {
    public static final l3 a(Context context) {
        int i16;
        Display defaultDisplay;
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        WindowMetrics currentWindowMetrics2;
        Rect bounds2;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (Build.VERSION.SDK_INT >= 30) {
            int iHeight = 0;
            int iWidth = (windowManager == null || (currentWindowMetrics2 = windowManager.getCurrentWindowMetrics()) == null || (bounds2 = currentWindowMetrics2.getBounds()) == null) ? 0 : bounds2.width();
            if (windowManager != null && (currentWindowMetrics = windowManager.getCurrentWindowMetrics()) != null && (bounds = currentWindowMetrics.getBounds()) != null) {
                iHeight = bounds.height();
            }
            if (iWidth != 0 && iHeight != 0) {
                return new l3(iWidth, iHeight);
            }
        }
        Point point = new Point();
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getRealSize(point);
        }
        int i17 = point.x;
        return (i17 == 0 || (i16 = point.y) == 0) ? new l3(context.getResources().getDisplayMetrics().widthPixels, context.getResources().getDisplayMetrics().heightPixels) : new l3(i17, i16);
    }

    public static final boolean b(Context ctx) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        l3 l3VarA = a(ctx);
        DisplayMetrics displayMetrics = ctx.getResources().getDisplayMetrics();
        return (ctx.getResources().getConfiguration().screenLayout & 15) >= 3 && Math.sqrt(Math.pow((double) (((float) l3VarA.f85254a) / displayMetrics.xdpi), 2.0d) + Math.pow((double) (((float) l3VarA.f85255b) / displayMetrics.ydpi), 2.0d)) >= 7.5d;
    }
}
