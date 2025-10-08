package androidx.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import n5.u0;
import org.xmlpull.v1.XmlPullParser;
import w3.r;
import x3.f;

/* loaded from: classes12.dex */
public class PatternPathMotion extends PathMotion {

    /* renamed from: a, reason: collision with root package name */
    public final Path f8060a = new Path();

    /* renamed from: b, reason: collision with root package name */
    public final Matrix f8061b = new Matrix();

    public PatternPathMotion(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u0.f308869j);
        try {
            String strG = r.g(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "patternPathData", 0);
            if (strG == null) {
                throw new RuntimeException("pathData must be supplied for patternPathMotion");
            }
            b(f.c(strG));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.transition.PathMotion
    public Path a(float f16, float f17, float f18, float f19) {
        float f26 = f19 - f17;
        float fSqrt = (float) Math.sqrt((r6 * r6) + (f26 * f26));
        double dAtan2 = Math.atan2(f26, f18 - f16);
        Matrix matrix = this.f8061b;
        matrix.setScale(fSqrt, fSqrt);
        matrix.postRotate((float) Math.toDegrees(dAtan2));
        matrix.postTranslate(f16, f17);
        Path path = new Path();
        this.f8060a.transform(matrix, path);
        return path;
    }

    public void b(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float[] fArr = new float[2];
        pathMeasure.getPosTan(pathMeasure.getLength(), fArr, null);
        float f16 = fArr[0];
        float f17 = fArr[1];
        pathMeasure.getPosTan(0.0f, fArr, null);
        float f18 = fArr[0];
        float f19 = fArr[1];
        if (f18 == f16 && f19 == f17) {
            throw new IllegalArgumentException("pattern must not end at the starting point");
        }
        Matrix matrix = this.f8061b;
        matrix.setTranslate(-f18, -f19);
        float f26 = f17 - f19;
        float fSqrt = 1.0f / ((float) Math.sqrt((r2 * r2) + (f26 * f26)));
        matrix.postScale(fSqrt, fSqrt);
        matrix.postRotate((float) Math.toDegrees(-Math.atan2(f26, f16 - f18)));
        path.transform(matrix, this.f8060a);
    }
}
