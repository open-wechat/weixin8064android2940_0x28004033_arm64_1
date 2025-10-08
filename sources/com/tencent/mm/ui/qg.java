package com.tencent.mm.ui;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;

/* loaded from: classes7.dex */
public abstract class qg {
    public static final pg a(Context context) {
        int i16;
        Display defaultDisplay;
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        WindowMetrics currentWindowMetrics2;
        Rect bounds2;
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.d(context);
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (Build.VERSION.SDK_INT >= 30) {
            Integer numValueOf = null;
            Integer numValueOf2 = (windowManager == null || (currentWindowMetrics2 = windowManager.getCurrentWindowMetrics()) == null || (bounds2 = currentWindowMetrics2.getBounds()) == null) ? null : Integer.valueOf(bounds2.width());
            if (windowManager != null && (currentWindowMetrics = windowManager.getCurrentWindowMetrics()) != null && (bounds = currentWindowMetrics.getBounds()) != null) {
                numValueOf = Integer.valueOf(bounds.height());
            }
            if ((numValueOf2 == null || numValueOf2.intValue() != 0) && (numValueOf == null || numValueOf.intValue() != 0)) {
                kotlin.jvm.internal.o.d(numValueOf2);
                int iIntValue = numValueOf2.intValue();
                kotlin.jvm.internal.o.d(numValueOf);
                return new pg(iIntValue, numValueOf.intValue());
            }
        }
        Point point = new Point();
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getRealSize(point);
        }
        int i17 = point.x;
        return (i17 == 0 || (i16 = point.y) == 0) ? new pg(context.getResources().getDisplayMetrics().widthPixels, context.getResources().getDisplayMetrics().heightPixels) : new pg(i17, i16);
    }
}
