package com.tencent.mapsdk.internal;

import android.animation.ObjectAnimator;
import android.view.View;

/* loaded from: classes11.dex */
public final class kk {
    private static void a(View view, float f16) {
        view.setAlpha(f16);
    }

    private static boolean b(String str, String str2, int i16) {
        return a(str, str2, i16) > 0;
    }

    private static boolean c(String str, String str2, int i16) {
        return a(str, str2, i16) == 0;
    }

    private static void a(View view, float f16, float f17) {
        view.setScaleX(f16);
        view.setScaleY(f17);
    }

    private static void a(Object obj, String str, int i16, float... fArr) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(obj, str, fArr[0], fArr[1]);
        objectAnimatorOfFloat.setDuration(i16);
        objectAnimatorOfFloat.start();
    }

    public static boolean a(String str, String str2) {
        return a(str, str2, 3) < 0;
    }

    public static int a(String str, String str2, int i16) {
        int i17 = 0;
        if (hr.a(str) || hr.a(str2) || str.equals(str2)) {
            return 0;
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int iCompareTo = 0;
        while (i17 < i16) {
            try {
                iCompareTo = Integer.valueOf(Integer.parseInt(i17 < strArrSplit.length ? strArrSplit[i17] : "0")).compareTo(Integer.valueOf(Integer.parseInt(i17 < strArrSplit2.length ? strArrSplit2[i17] : "0")));
            } catch (Exception unused) {
            }
            if (iCompareTo != 0) {
                break;
            }
            i17++;
        }
        return iCompareTo;
    }
}
