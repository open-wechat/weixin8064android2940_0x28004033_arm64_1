package v9;

import android.R;
import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import g4.o1;
import g4.x0;
import g4.y0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class f {
    public float A;
    public int[] B;
    public boolean C;
    public final TextPaint D;
    public final TextPaint E;
    public TimeInterpolator F;
    public TimeInterpolator G;
    public float H;
    public float I;

    /* renamed from: J */
    public float f380279J;
    public int K;
    public float L;
    public float M;
    public float N;
    public int O;

    /* renamed from: a */
    public final View f380280a;

    /* renamed from: b */
    public boolean f380281b;

    /* renamed from: c */
    public float f380282c;

    /* renamed from: d */
    public final Rect f380283d;

    /* renamed from: e */
    public final Rect f380284e;

    /* renamed from: f */
    public final RectF f380285f;

    /* renamed from: g */
    public int f380286g = 16;

    /* renamed from: h */
    public int f380287h = 16;

    /* renamed from: i */
    public float f380288i = 15.0f;

    /* renamed from: j */
    public float f380289j = 15.0f;

    /* renamed from: k */
    public ColorStateList f380290k;

    /* renamed from: l */
    public ColorStateList f380291l;

    /* renamed from: m */
    public float f380292m;

    /* renamed from: n */
    public float f380293n;

    /* renamed from: o */
    public float f380294o;

    /* renamed from: p */
    public float f380295p;

    /* renamed from: q */
    public float f380296q;

    /* renamed from: r */
    public float f380297r;

    /* renamed from: s */
    public Typeface f380298s;

    /* renamed from: t */
    public Typeface f380299t;

    /* renamed from: u */
    public Typeface f380300u;

    /* renamed from: v */
    public CharSequence f380301v;

    /* renamed from: w */
    public CharSequence f380302w;

    /* renamed from: x */
    public boolean f380303x;

    /* renamed from: y */
    public Bitmap f380304y;

    /* renamed from: z */
    public float f380305z;

    public f(View view) {
        this.f380280a = view;
        TextPaint textPaint = new TextPaint(129);
        this.D = textPaint;
        this.E = new TextPaint(textPaint);
        this.f380284e = new Rect();
        this.f380283d = new Rect();
        this.f380285f = new RectF();
    }

    public static int a(int i16, int i17, float f16) {
        float f17 = 1.0f - f16;
        return Color.argb((int) ((Color.alpha(i16) * f17) + (Color.alpha(i17) * f16)), (int) ((Color.red(i16) * f17) + (Color.red(i17) * f16)), (int) ((Color.green(i16) * f17) + (Color.green(i17) * f16)), (int) ((Color.blue(i16) * f17) + (Color.blue(i17) * f16)));
    }

    public static float f(float f16, float f17, float f18, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f18 = timeInterpolator.getInterpolation(f18);
        }
        TimeInterpolator timeInterpolator2 = m9.a.f303588a;
        return f16 + (f18 * (f17 - f16));
    }

    public final boolean b(CharSequence charSequence) {
        WeakHashMap weakHashMap = o1.f235921a;
        return ((e4.i) (y0.d(this.f380280a) == 1 ? e4.k.f218383d : e4.k.f218382c)).b(charSequence, 0, charSequence.length());
    }

    public final void c(float f16) {
        boolean z16;
        float f17;
        if (this.f380301v == null) {
            return;
        }
        float fWidth = this.f380284e.width();
        float fWidth2 = this.f380283d.width();
        if (Math.abs(f16 - this.f380289j) < 0.001f) {
            f17 = this.f380289j;
            this.f380305z = 1.0f;
            Typeface typeface = this.f380300u;
            Typeface typeface2 = this.f380298s;
            if (typeface != typeface2) {
                this.f380300u = typeface2;
                z16 = true;
            } else {
                z16 = false;
            }
        } else {
            float f18 = this.f380288i;
            Typeface typeface3 = this.f380300u;
            Typeface typeface4 = this.f380299t;
            if (typeface3 != typeface4) {
                this.f380300u = typeface4;
                z16 = true;
            } else {
                z16 = false;
            }
            if (Math.abs(f16 - f18) < 0.001f) {
                this.f380305z = 1.0f;
            } else {
                this.f380305z = f16 / this.f380288i;
            }
            float f19 = this.f380289j / this.f380288i;
            fWidth = fWidth2 * f19 > fWidth ? Math.min(fWidth / f19, fWidth2) : fWidth2;
            f17 = f18;
        }
        if (fWidth > 0.0f) {
            z16 = this.A != f17 || this.C || z16;
            this.A = f17;
            this.C = false;
        }
        if (this.f380302w == null || z16) {
            TextPaint textPaint = this.D;
            textPaint.setTextSize(this.A);
            textPaint.setTypeface(this.f380300u);
            textPaint.setLinearText(this.f380305z != 1.0f);
            CharSequence charSequenceEllipsize = TextUtils.ellipsize(this.f380301v, textPaint, fWidth, TextUtils.TruncateAt.END);
            if (TextUtils.equals(charSequenceEllipsize, this.f380302w)) {
                return;
            }
            this.f380302w = charSequenceEllipsize;
            this.f380303x = b(charSequenceEllipsize);
        }
    }

    public void d(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f380302w != null && this.f380281b) {
            float f16 = this.f380296q;
            float f17 = this.f380297r;
            TextPaint textPaint = this.D;
            textPaint.ascent();
            textPaint.descent();
            float f18 = this.f380305z;
            if (f18 != 1.0f) {
                canvas.scale(f18, f18, f16, f17);
            }
            CharSequence charSequence = this.f380302w;
            canvas.drawText(charSequence, 0, charSequence.length(), f16, f17, textPaint);
        }
        canvas.restoreToCount(iSave);
    }

    public int e() {
        int[] iArr = this.B;
        return iArr != null ? this.f380291l.getColorForState(iArr, 0) : this.f380291l.getDefaultColor();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g() {
        /*
            r2 = this;
            android.graphics.Rect r0 = r2.f380284e
            int r1 = r0.width()
            if (r1 <= 0) goto L1e
            int r0 = r0.height()
            if (r0 <= 0) goto L1e
            android.graphics.Rect r0 = r2.f380283d
            int r1 = r0.width()
            if (r1 <= 0) goto L1e
            int r0 = r0.height()
            if (r0 <= 0) goto L1e
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            r2.f380281b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v9.f.g():void");
    }

    public final Typeface h(int i16) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = this.f380280a.getContext().obtainStyledAttributes(i16, new int[]{R.attr.fontFamily});
        try {
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                return Typeface.create(string, 0);
            }
            typedArrayObtainStyledAttributes.recycle();
            return null;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void i() {
        View view = this.f380280a;
        if (view.getHeight() <= 0 || view.getWidth() <= 0) {
            return;
        }
        float f16 = this.A;
        c(this.f380289j);
        CharSequence charSequence = this.f380302w;
        TextPaint textPaint = this.D;
        float fMeasureText = charSequence != null ? textPaint.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f380287h, this.f380303x ? 1 : 0);
        int i16 = absoluteGravity & 112;
        Rect rect = this.f380284e;
        if (i16 == 48) {
            this.f380293n = rect.top - textPaint.ascent();
        } else if (i16 != 80) {
            this.f380293n = rect.centerY() + (((textPaint.descent() - textPaint.ascent()) / 2.0f) - textPaint.descent());
        } else {
            this.f380293n = rect.bottom;
        }
        int i17 = absoluteGravity & 8388615;
        if (i17 == 1) {
            this.f380295p = rect.centerX() - (fMeasureText / 2.0f);
        } else if (i17 != 5) {
            this.f380295p = rect.left;
        } else {
            this.f380295p = rect.right - fMeasureText;
        }
        c(this.f380288i);
        CharSequence charSequence2 = this.f380302w;
        float fMeasureText2 = charSequence2 != null ? textPaint.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f380286g, this.f380303x ? 1 : 0);
        int i18 = absoluteGravity2 & 112;
        Rect rect2 = this.f380283d;
        if (i18 == 48) {
            this.f380292m = rect2.top - textPaint.ascent();
        } else if (i18 != 80) {
            this.f380292m = rect2.centerY() + (((textPaint.descent() - textPaint.ascent()) / 2.0f) - textPaint.descent());
        } else {
            this.f380292m = rect2.bottom;
        }
        int i19 = absoluteGravity2 & 8388615;
        if (i19 == 1) {
            this.f380294o = rect2.centerX() - (fMeasureText2 / 2.0f);
        } else if (i19 != 5) {
            this.f380294o = rect2.left;
        } else {
            this.f380294o = rect2.right - fMeasureText2;
        }
        Bitmap bitmap = this.f380304y;
        if (bitmap != null) {
            bitmap.recycle();
            this.f380304y = null;
        }
        n(f16);
        float f17 = this.f380282c;
        RectF rectF = this.f380285f;
        rectF.left = f(rect2.left, rect.left, f17, this.F);
        rectF.top = f(this.f380292m, this.f380293n, f17, this.F);
        rectF.right = f(rect2.right, rect.right, f17, this.F);
        rectF.bottom = f(rect2.bottom, rect.bottom, f17, this.F);
        this.f380296q = f(this.f380294o, this.f380295p, f17, this.F);
        this.f380297r = f(this.f380292m, this.f380293n, f17, this.F);
        n(f(this.f380288i, this.f380289j, f17, this.G));
        ColorStateList colorStateList = this.f380291l;
        ColorStateList colorStateList2 = this.f380290k;
        if (colorStateList != colorStateList2) {
            int[] iArr = this.B;
            textPaint.setColor(a(iArr != null ? colorStateList2.getColorForState(iArr, 0) : colorStateList2.getDefaultColor(), e(), f17));
        } else {
            textPaint.setColor(e());
        }
        textPaint.setShadowLayer(f(this.L, this.H, f17, null), f(this.M, this.I, f17, null), f(this.N, this.f380279J, f17, null), a(this.O, this.K, f17));
        WeakHashMap weakHashMap = o1.f235921a;
        x0.k(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(int r7) {
        /*
            r6 = this;
            android.view.View r0 = r6.f380280a
            android.content.Context r0 = r0.getContext()
            int[] r1 = g0.a.f234479y
            android.content.res.TypedArray r1 = r0.obtainStyledAttributes(r7, r1)
            r2 = 3
            boolean r3 = r1.hasValue(r2)
            r4 = 0
            if (r3 == 0) goto L2f
            boolean r3 = r1.hasValue(r2)
            if (r3 == 0) goto L29
            int r3 = r1.getResourceId(r2, r4)
            if (r3 == 0) goto L29
            java.lang.Object r5 = h0.a.f257187a
            android.content.res.ColorStateList r0 = r0.getColorStateList(r3)
            if (r0 == 0) goto L29
            goto L2d
        L29:
            android.content.res.ColorStateList r0 = r1.getColorStateList(r2)
        L2d:
            r6.f380291l = r0
        L2f:
            boolean r0 = r1.hasValue(r4)
            if (r0 == 0) goto L3f
            float r0 = r6.f380289j
            int r0 = (int) r0
            int r0 = r1.getDimensionPixelSize(r4, r0)
            float r0 = (float) r0
            r6.f380289j = r0
        L3f:
            r0 = 6
            int r0 = r1.getInt(r0, r4)
            r6.K = r0
            r0 = 7
            r2 = 0
            float r0 = r1.getFloat(r0, r2)
            r6.I = r0
            r0 = 8
            float r0 = r1.getFloat(r0, r2)
            r6.f380279J = r0
            r0 = 9
            float r0 = r1.getFloat(r0, r2)
            r6.H = r0
            r1.recycle()
            android.graphics.Typeface r7 = r6.h(r7)
            r6.f380298s = r7
            r6.i()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v9.f.j(int):void");
    }

    public void k(ColorStateList colorStateList) {
        if (this.f380291l != colorStateList) {
            this.f380291l = colorStateList;
            i();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(int r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            android.view.View r0 = r6.f380280a
            android.content.Context r0 = r0.getContext()
            int[] r1 = g0.a.f234479y
            android.content.res.TypedArray r1 = r0.obtainStyledAttributes(r7, r1)
            r2 = 3
            boolean r3 = r1.hasValue(r2)
            r4 = 0
            if (r3 == 0) goto L2f
            boolean r3 = r1.hasValue(r2)
            if (r3 == 0) goto L29
            int r3 = r1.getResourceId(r2, r4)
            if (r3 == 0) goto L29
            java.lang.Object r5 = h0.a.f257187a
            android.content.res.ColorStateList r0 = r0.getColorStateList(r3)
            if (r0 == 0) goto L29
            goto L2d
        L29:
            android.content.res.ColorStateList r0 = r1.getColorStateList(r2)
        L2d:
            r6.f380290k = r0
        L2f:
            boolean r0 = r1.hasValue(r4)
            if (r0 == 0) goto L3f
            float r0 = r6.f380288i
            int r0 = (int) r0
            int r0 = r1.getDimensionPixelSize(r4, r0)
            float r0 = (float) r0
            r6.f380288i = r0
        L3f:
            r0 = 6
            int r0 = r1.getInt(r0, r4)
            r6.O = r0
            r0 = 7
            r2 = 0
            float r0 = r1.getFloat(r0, r2)
            r6.M = r0
            r0 = 8
            float r0 = r1.getFloat(r0, r2)
            r6.N = r0
            r0 = 9
            float r0 = r1.getFloat(r0, r2)
            r6.L = r0
            r1.recycle()
            android.graphics.Typeface r7 = r6.h(r7)
            r6.f380299t = r7
            r6.i()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v9.f.l(int):void");
    }

    public void m(float f16) {
        float fA = a4.a.a(f16, 0.0f, 1.0f);
        if (fA != this.f380282c) {
            this.f380282c = fA;
            RectF rectF = this.f380285f;
            float f17 = this.f380283d.left;
            Rect rect = this.f380284e;
            rectF.left = f(f17, rect.left, fA, this.F);
            rectF.top = f(this.f380292m, this.f380293n, fA, this.F);
            rectF.right = f(r1.right, rect.right, fA, this.F);
            rectF.bottom = f(r1.bottom, rect.bottom, fA, this.F);
            this.f380296q = f(this.f380294o, this.f380295p, fA, this.F);
            this.f380297r = f(this.f380292m, this.f380293n, fA, this.F);
            n(f(this.f380288i, this.f380289j, fA, this.G));
            ColorStateList colorStateList = this.f380291l;
            ColorStateList colorStateList2 = this.f380290k;
            TextPaint textPaint = this.D;
            if (colorStateList != colorStateList2) {
                int[] iArr = this.B;
                textPaint.setColor(a(iArr != null ? colorStateList2.getColorForState(iArr, 0) : colorStateList2.getDefaultColor(), e(), fA));
            } else {
                textPaint.setColor(e());
            }
            textPaint.setShadowLayer(f(this.L, this.H, fA, null), f(this.M, this.I, fA, null), f(this.N, this.f380279J, fA, null), a(this.O, this.K, fA));
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(this.f380280a);
        }
    }

    public final void n(float f16) {
        c(f16);
        WeakHashMap weakHashMap = o1.f235921a;
        x0.k(this.f380280a);
    }

    public final boolean o(int[] iArr) {
        ColorStateList colorStateList;
        this.B = iArr;
        ColorStateList colorStateList2 = this.f380291l;
        if (!((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f380290k) != null && colorStateList.isStateful()))) {
            return false;
        }
        i();
        return true;
    }
}
