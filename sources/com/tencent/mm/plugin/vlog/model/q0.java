package com.tencent.mm.plugin.vlog.model;

import android.graphics.Matrix;
import android.graphics.RectF;

/* loaded from: classes10.dex */
public abstract class q0 {
    public static final float a(Matrix matrix) {
        kotlin.jvm.internal.o.g(matrix, "<this>");
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float f16 = fArr[0];
        float f17 = fArr[3];
        return (float) Math.sqrt((f16 * f16) + (f17 * f17));
    }

    public static final void b(Matrix matrix, RectF src, RectF dst) {
        kotlin.jvm.internal.o.g(matrix, "<this>");
        kotlin.jvm.internal.o.g(src, "src");
        kotlin.jvm.internal.o.g(dst, "dst");
        matrix.reset();
        float fMax = Math.max(dst.height() / src.height(), dst.width() / src.width());
        matrix.postTranslate(-src.centerX(), -src.centerY());
        matrix.postScale(fMax, fMax);
        matrix.postTranslate(dst.centerX(), dst.centerY());
    }
}
