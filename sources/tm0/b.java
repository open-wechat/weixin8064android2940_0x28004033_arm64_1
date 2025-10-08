package tm0;

import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import um0.i;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f365755a = new b();

    public static final float b(float f16) {
        float f17 = 1.0f;
        if (f16 <= 1.0f) {
            f17 = 0.0f;
            if (f16 >= 0.0f) {
                return f16;
            }
        }
        return f17;
    }

    public final float[] a(int i16, int i17, int i18, Point textureValidLTPoint, Point textureValidRBPoint, int i19, int i26, int i27, Rect rect) {
        float f16;
        float f17;
        float f18;
        o.g(textureValidLTPoint, "textureValidLTPoint");
        o.g(textureValidRBPoint, "textureValidRBPoint");
        float[] fArrCopyOf = Arrays.copyOf(i.f374263d, 8);
        o.f(fArrCopyOf, "copyOf(...)");
        float f19 = i17;
        float f26 = 1;
        float f27 = i18;
        RectF rectF = new RectF(textureValidLTPoint.x / f19, (textureValidLTPoint.y - f26) / f27, (textureValidRBPoint.x - f26) / f19, textureValidRBPoint.y / f27);
        float f28 = rectF.left;
        float fMin = rectF.top;
        float f29 = rectF.right;
        float fMin2 = rectF.bottom;
        if (i16 == 2) {
            boolean z16 = i19 == 90 || i19 == 270;
            int i28 = textureValidRBPoint.x - textureValidLTPoint.x;
            int i29 = textureValidLTPoint.y - textureValidRBPoint.y;
            int i36 = z16 ? i29 : i28;
            if (!z16) {
                i28 = i29;
            }
            float f36 = i26;
            float f37 = i36;
            float f38 = f36 / f37;
            float f39 = i27;
            float f46 = i28;
            float f47 = f39 / f46;
            float f48 = 0.0f;
            if (f38 < f47) {
                f48 = f37 - (f36 / f47);
                f16 = 0.0f;
            } else {
                f16 = f38 > f47 ? f46 - (f39 / f38) : 0.0f;
            }
            if (z16) {
                f18 = (f16 / 2.0f) / f46;
                f17 = (f48 / 2.0f) / f37;
            } else {
                float f49 = (f48 / 2.0f) / f37;
                f17 = (f16 / 2.0f) / f46;
                f18 = f49;
            }
            f28 += f18;
            f29 -= f18;
            fMin2 += f17;
            fMin -= f17;
        } else if (i16 != 3) {
            if (i16 == 4 && rect != null) {
                float fB = b(rect.left / f19);
                float fB2 = b(rect.right / f19);
                float fB3 = b(rect.bottom / f27);
                float fB4 = b(rect.top / f27);
                float fAbs = Math.abs(f29 - f28);
                float fAbs2 = Math.abs(fMin2 - fMin);
                f28 += fB * fAbs;
                f29 = f28 + (fAbs * fB2);
                fMin2 = Math.min(fMin, fMin2) + (fB3 * fAbs2);
                fMin = Math.min(fMin, fMin2) + (fAbs2 * fB4);
            }
        } else if (rect != null) {
            int iWidth = rect.width();
            int iHeight = rect.height();
            if (rect.left == 0) {
                float f56 = (i17 - iWidth) / f19;
                f28 = f56;
                f29 = 1.0f - f56;
            } else {
                float f57 = (i17 - iWidth) / f19;
                f29 = f57;
                f28 = 1.0f - f57;
            }
            if (rect.top == 0) {
                fMin = (i18 - iHeight) / f27;
                fMin2 = 1.0f - fMin;
            } else {
                fMin2 = (i18 - iHeight) / f27;
                fMin = 1.0f - fMin2;
            }
        }
        fArrCopyOf[0] = f28;
        fArrCopyOf[1] = fMin;
        fArrCopyOf[2] = f29;
        fArrCopyOf[3] = fMin;
        fArrCopyOf[4] = f28;
        fArrCopyOf[5] = fMin2;
        fArrCopyOf[6] = f29;
        fArrCopyOf[7] = fMin2;
        return fArrCopyOf;
    }
}
