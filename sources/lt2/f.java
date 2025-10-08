package lt2;

import android.graphics.Point;
import android.graphics.Rect;
import kotlin.jvm.internal.o;
import y10.n0;

/* loaded from: classes10.dex */
public final class f implements a {

    /* renamed from: a */
    public final n0 f300420a;

    /* renamed from: b */
    public int f300421b;

    /* renamed from: c */
    public int f300422c;

    public f(n0 config) {
        o.g(config, "config");
        this.f300420a = config;
    }

    public final Rect b(int i16, int i17, Rect rect) {
        if (rect.left < 0) {
            rect.left = 0;
        }
        if (rect.top < 0) {
            rect.top = 0;
        }
        if (rect.bottom < 0) {
            rect.bottom = 0;
        }
        if (rect.right < 0) {
            rect.right = 0;
        }
        if (rect.bottom > i17) {
            rect.bottom = i17;
        }
        if (rect.right > i16) {
            rect.right = i16;
        }
        return rect;
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x057a  */
    @Override // lt2.a
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public y10.o0 a(java.lang.String r34, int r35, android.graphics.Matrix r36, android.graphics.Rect r37, android.graphics.Rect r38, android.graphics.Rect r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lt2.f.a(java.lang.String, int, android.graphics.Matrix, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect):y10.o0");
    }

    public final Point d(float f16, float f17, int i16, int i17, float f18) {
        float f19 = i16 / 2.0f;
        float f26 = i17 / 2.0f;
        double d16 = (f18 / 180.0f) * 3.141592653589793d;
        double dSin = Math.sin(d16);
        double dCos = Math.cos(d16);
        double d17 = f16 - f19;
        double d18 = f17 - f26;
        Float fValueOf = Float.valueOf((float) ((d17 * dCos) - (d18 * dSin)));
        Float fValueOf2 = Float.valueOf((float) ((d17 * dSin) + (d18 * dCos)));
        return !(((f18 % 180.0f) > 0.0f ? 1 : ((f18 % 180.0f) == 0.0f ? 0 : -1)) == 0) ? new Point(fi5.d.b(fValueOf.floatValue() + f26), fi5.d.b(fValueOf2.floatValue() + f19)) : new Point(fi5.d.b(fValueOf.floatValue() + f19), fi5.d.b(fValueOf2.floatValue() + f26));
    }
}
