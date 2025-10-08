package ld2;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;

/* loaded from: classes9.dex */
public final class r1 {

    /* renamed from: a, reason: collision with root package name */
    public static final r1 f297781a = new r1();

    public final Drawable a(n1 n1Var, n1 n1Var2, float f16, float f17) {
        ShapeDrawable shapeDrawable;
        ShapeDrawable shapeDrawable2;
        if (n1Var != null) {
            float[] fArr = new float[8];
            for (int i16 = 0; i16 < 8; i16++) {
                fArr[i16] = f16;
            }
            shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
            shapeDrawable.setShaderFactory(new p1(n1Var));
        } else {
            shapeDrawable = null;
        }
        if (n1Var2 != null) {
            float[] fArr2 = new float[8];
            for (int i17 = 0; i17 < 8; i17++) {
                fArr2[i17] = f16;
            }
            RectF rectF = new RectF(f17, f17, f17, f17);
            float[] fArr3 = new float[8];
            for (int i18 = 0; i18 < 8; i18++) {
                float f18 = f16 - f17;
                if (f18 < 0.0f) {
                    f18 = 0.0f;
                }
                fArr3[i18] = f18;
            }
            shapeDrawable2 = new ShapeDrawable(new RoundRectShape(fArr2, rectF, fArr3));
            shapeDrawable2.setShaderFactory(new q1(n1Var2));
        } else {
            shapeDrawable2 = null;
        }
        if (shapeDrawable != null) {
            if (shapeDrawable2 != null) {
                return new LayerDrawable(new ShapeDrawable[]{shapeDrawable, shapeDrawable2});
            }
        }
        if (shapeDrawable != null) {
            return shapeDrawable;
        }
        if (shapeDrawable2 != null) {
            return shapeDrawable2;
        }
        return null;
    }
}
