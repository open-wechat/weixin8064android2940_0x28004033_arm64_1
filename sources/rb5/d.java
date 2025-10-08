package rb5;

import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import java.util.HashMap;

/* loaded from: classes12.dex */
public class d implements b {

    /* renamed from: x */
    public static final TextPaint f344112x = new TextPaint(1);

    /* renamed from: d */
    public final c f344113d;

    /* renamed from: e */
    public final char[] f344114e;

    /* renamed from: f */
    public final int f344115f;

    /* renamed from: g */
    public final int f344116g;

    /* renamed from: h */
    public final int f344117h;

    /* renamed from: i */
    public final float[] f344118i;

    /* renamed from: m */
    public final float f344119m;

    /* renamed from: n */
    public final boolean f344120n;

    /* renamed from: o */
    public final float f344121o;

    /* renamed from: p */
    public final float f344122p;

    /* renamed from: q */
    public float f344123q = -1.0f;

    /* renamed from: r */
    public final float f344124r;

    /* renamed from: s */
    public final float f344125s;

    /* renamed from: t */
    public final RectF f344126t;

    /* renamed from: u */
    public final RectF f344127u;

    /* renamed from: v */
    public final int f344128v;

    /* renamed from: w */
    public final float f344129w;

    public d(c cVar, char[] cArr, int i16, int i17, float f16, float f17, float[] fArr, float f18, float f19, float f26, TextPaint textPaint, boolean z16, float f27, int i18, int i19, float f28) {
        this.f344124r = 0.0f;
        this.f344125s = 0.0f;
        RectF rectF = new RectF();
        this.f344126t = rectF;
        RectF rectF2 = new RectF();
        this.f344127u = rectF2;
        this.f344113d = cVar;
        this.f344114e = cArr;
        this.f344115f = i16;
        this.f344116g = i17;
        this.f344117h = i18;
        this.f344118i = fArr;
        this.f344119m = f26;
        this.f344124r = f27;
        this.f344120n = z16;
        this.f344121o = f19;
        this.f344122p = f18;
        this.f344125s = f28;
        this.f344128v = i19;
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float f29 = fontMetrics.leading;
        float f36 = fontMetrics.top;
        float f37 = f29 - f36;
        float f38 = fontMetrics.bottom;
        float f39 = f38 - f29;
        float f46 = (f17 + (((f19 - f38) + f36) / 2.0f)) - f36;
        this.f344129w = f46;
        rectF.set(f16, f46 - f37, f18 + f16, f39 + f46);
        rectF2.set(f16, f46 - f37, f16 + f28, rectF.top + f19);
    }

    public float a() {
        float f16;
        float f17 = this.f344123q;
        if (f17 != -1.0f) {
            return f17;
        }
        int i16 = this.f344128v & 7;
        int i17 = this.f344115f;
        if (i16 == 1) {
            int i18 = i17;
            int i19 = i18;
            float f18 = 0.0f;
            while (true) {
                int i26 = this.f344116g;
                if (i18 >= i26) {
                    break;
                }
                i18++;
                float[] fArr = this.f344118i;
                if (i18 >= i26 || fArr[i18] != 0.0f) {
                    f18 += fArr[i19] + this.f344119m;
                    i19 = i18;
                }
            }
            f16 = (this.f344125s - f18) / 2.0f;
        } else {
            f16 = 0.0f;
        }
        float fMax = Math.max(0.0f, f16);
        c cVar = this.f344113d;
        if (cVar.f344107v.a(i17, i17 + 1) == null) {
            HashMap map = cVar.f344094i;
            char[] cArr = this.f344114e;
            if (map.containsKey(Character.valueOf(cArr[i17]))) {
                float fFloatValue = fMax - ((Float) cVar.f344094i.get(Character.valueOf(cArr[i17]))).floatValue();
                this.f344123q = fFloatValue;
                return fFloatValue;
            }
        }
        this.f344123q = fMax;
        return fMax;
    }

    public int b(int i16, int i17) {
        int i18;
        float f16;
        float[] fArr;
        RectF rectF = this.f344126t;
        float fA = rectF.left + a();
        int i19 = this.f344115f;
        int i26 = i19;
        int i27 = i26;
        int i28 = i27;
        while (true) {
            boolean z16 = false;
            while (true) {
                i18 = this.f344116g;
                if (i26 >= i18) {
                    return i18;
                }
                i26++;
                f16 = this.f344124r;
                fArr = this.f344118i;
                if (i26 >= i18) {
                    break;
                }
                float f17 = fArr[i26];
                if (f17 != 0.0f) {
                    if (!z16) {
                        z16 = this.f344120n && f17 == f16;
                        if (!z16) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i27++;
            }
            if (z16) {
                fA += f16;
            }
            float f18 = fArr[i28] + this.f344119m + fA;
            float f19 = i16;
            if (fA <= f19 && f19 < f18) {
                return i27;
            }
            if (fA > f19) {
                return i19;
            }
            if (f19 > rectF.right) {
                return i18 == this.f344114e.length ? i18 : i18 - 1;
            }
            i27++;
            i28 = i26;
            fA = f18;
        }
    }

    public float c(int i16) {
        float f16;
        float[] fArr;
        float fA = this.f344126t.left + a();
        int i17 = this.f344115f;
        loop0: while (true) {
            int i18 = i17;
            boolean z16 = false;
            while (true) {
                int i19 = this.f344116g;
                if (i17 < i19 && i17 < i16) {
                    i17++;
                    f16 = this.f344124r;
                    fArr = this.f344118i;
                    if (i17 >= i19) {
                        break;
                    }
                    float f17 = fArr[i17];
                    if (f17 != 0.0f) {
                        if (!z16) {
                            z16 = this.f344120n && f17 == f16;
                            if (!z16) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                } else {
                    break loop0;
                }
            }
            if (z16) {
                fA += f16;
            }
            fA += fArr[i18] + this.f344119m;
        }
        return fA;
    }

    public RectF d(int i16, int i17) {
        float f16;
        float[] fArr;
        RectF rectF = new RectF();
        if (i16 >= i17) {
            return rectF;
        }
        float fA = a();
        int i18 = this.f344115f;
        while (true) {
            f16 = this.f344119m;
            fArr = this.f344118i;
            if (i18 >= i16) {
                break;
            }
            fA += fArr[i18] + f16;
            i18++;
        }
        float f17 = fA;
        while (i16 < i17) {
            f17 += fArr[i16] + f16;
            i16++;
        }
        RectF rectF2 = this.f344126t;
        rectF.set(fA, rectF2.top, f17, rectF2.bottom);
        return rectF;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof b)) {
            b bVar = (b) obj;
            int i16 = ((d) bVar).f344115f;
            int i17 = this.f344115f;
            if (i16 == i17) {
                d dVar = (d) bVar;
                int i18 = this.f344116g;
                if (dVar.f344116g == i18 && dVar.f344126t.equals(this.f344126t)) {
                    if (dVar.f344120n == this.f344120n) {
                        if (dVar.f344119m == this.f344119m && dVar.a() == this.f344123q) {
                            while (i17 < i18) {
                                if (this.f344118i[i17] != dVar.f344118i[i17]) {
                                    return false;
                                }
                                i17++;
                            }
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f344115f + this.f344116g + ((int) this.f344121o) + ((int) this.f344122p) + ((int) this.f344123q) + this.f344126t.hashCode();
    }

    public String toString() {
        return "MeasuredLine{mStart=" + this.f344115f + ", mEnd=" + this.f344116g + ", mLetter=" + this.f344119m + ", isSmartLetter=" + this.f344120n + ", mHeight=" + this.f344121o + ", mWidth=" + this.f344122p + ", mLeftOffset=" + this.f344123q + ", mLineRect=" + this.f344126t + ", mLineRect=" + this.f344127u + '}';
    }
}
