package com.tencent.liteav.base.util;

import android.graphics.PointF;
import java.util.List;

/* loaded from: classes11.dex */
public final class f {
    public static boolean a(float f16, float f17) {
        return Math.abs(f16 - f17) < 1.0E-6f;
    }

    public static float[] a(List<PointF> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        int size = list.size();
        float[] fArr = new float[size * 2];
        for (int i16 = 0; i16 < size; i16++) {
            PointF pointF = list.get(i16);
            int i17 = i16 * 2;
            fArr[i17] = pointF.x;
            fArr[i17 + 1] = pointF.y;
        }
        return fArr;
    }
}
