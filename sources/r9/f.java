package r9;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import com.google.android.material.chip.Chip;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import w3.p;
import y3.k;
import y3.l;

/* loaded from: classes12.dex */
public class f extends Drawable implements Drawable.Callback {

    /* renamed from: y1, reason: collision with root package name */
    public static final int[] f343407y1 = {R.attr.state_enabled};
    public boolean A;
    public Drawable B;
    public m9.h C;
    public m9.h D;
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public float f343408J;
    public float K;
    public float L;
    public final Context M;
    public final TextPaint N;
    public final Paint P;
    public final Paint.FontMetrics Q;
    public final RectF R;
    public final PointF S;
    public int T;
    public int U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public int Z;

    /* renamed from: d, reason: collision with root package name */
    public ColorStateList f343409d;

    /* renamed from: e, reason: collision with root package name */
    public float f343410e;

    /* renamed from: f, reason: collision with root package name */
    public float f343411f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f343412g;

    /* renamed from: h, reason: collision with root package name */
    public float f343413h;

    /* renamed from: i, reason: collision with root package name */
    public ColorStateList f343414i;

    /* renamed from: l1, reason: collision with root package name */
    public PorterDuff.Mode f343415l1;

    /* renamed from: m, reason: collision with root package name */
    public CharSequence f343416m;

    /* renamed from: n, reason: collision with root package name */
    public CharSequence f343417n;

    /* renamed from: o, reason: collision with root package name */
    public y9.c f343418o;

    /* renamed from: p, reason: collision with root package name */
    public final p f343419p = new d(this);

    /* renamed from: p0, reason: collision with root package name */
    public ColorFilter f343420p0;

    /* renamed from: p1, reason: collision with root package name */
    public int[] f343421p1;

    /* renamed from: q, reason: collision with root package name */
    public boolean f343422q;

    /* renamed from: q1, reason: collision with root package name */
    public boolean f343423q1;

    /* renamed from: r, reason: collision with root package name */
    public Drawable f343424r;

    /* renamed from: r1, reason: collision with root package name */
    public ColorStateList f343425r1;

    /* renamed from: s, reason: collision with root package name */
    public ColorStateList f343426s;

    /* renamed from: s1, reason: collision with root package name */
    public WeakReference f343427s1;

    /* renamed from: t, reason: collision with root package name */
    public float f343428t;

    /* renamed from: t1, reason: collision with root package name */
    public boolean f343429t1;

    /* renamed from: u, reason: collision with root package name */
    public boolean f343430u;

    /* renamed from: u1, reason: collision with root package name */
    public float f343431u1;

    /* renamed from: v, reason: collision with root package name */
    public Drawable f343432v;

    /* renamed from: v1, reason: collision with root package name */
    public TextUtils.TruncateAt f343433v1;

    /* renamed from: w, reason: collision with root package name */
    public ColorStateList f343434w;

    /* renamed from: w1, reason: collision with root package name */
    public boolean f343435w1;

    /* renamed from: x, reason: collision with root package name */
    public float f343436x;

    /* renamed from: x0, reason: collision with root package name */
    public PorterDuffColorFilter f343437x0;

    /* renamed from: x1, reason: collision with root package name */
    public int f343438x1;

    /* renamed from: y, reason: collision with root package name */
    public CharSequence f343439y;

    /* renamed from: y0, reason: collision with root package name */
    public ColorStateList f343440y0;

    /* renamed from: z, reason: collision with root package name */
    public boolean f343441z;

    public f(Context context) {
        TextPaint textPaint = new TextPaint(1);
        this.N = textPaint;
        this.P = new Paint(1);
        this.Q = new Paint.FontMetrics();
        this.R = new RectF();
        this.S = new PointF();
        this.Z = 255;
        this.f343415l1 = PorterDuff.Mode.SRC_IN;
        this.f343427s1 = new WeakReference(null);
        this.f343429t1 = true;
        this.M = context;
        this.f343416m = "";
        textPaint.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f343407y1;
        setState(iArr);
        if (!Arrays.equals(this.f343421p1, iArr)) {
            this.f343421p1 = iArr;
            if (D()) {
                h(getState(), iArr);
            }
        }
        this.f343435w1 = true;
    }

    public static boolean f(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public void A(y9.c cVar) {
        if (this.f343418o != cVar) {
            this.f343418o = cVar;
            if (cVar != null) {
                cVar.c(this.M, this.N, this.f343419p);
                this.f343429t1 = true;
            }
            onStateChange(getState());
            g();
        }
    }

    public final boolean B() {
        return this.A && this.B != null && this.X;
    }

    public final boolean C() {
        return this.f343422q && this.f343424r != null;
    }

    public final boolean D() {
        return this.f343430u && this.f343432v != null;
    }

    public final void E(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public final void a(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(this);
            y3.c.b(drawable, y3.c.a(this));
            drawable.setLevel(getLevel());
            drawable.setVisible(isVisible(), false);
            if (drawable == this.f343432v) {
                if (drawable.isStateful()) {
                    drawable.setState(this.f343421p1);
                }
                y3.b.h(drawable, this.f343434w);
            } else if (drawable.isStateful()) {
                drawable.setState(getState());
            }
        }
    }

    public final void b(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (C() || B()) {
            float f16 = this.E + this.F;
            if (y3.c.a(this) == 0) {
                float f17 = rect.left + f16;
                rectF.left = f17;
                rectF.right = f17 + this.f343428t;
            } else {
                float f18 = rect.right - f16;
                rectF.right = f18;
                rectF.left = f18 - this.f343428t;
            }
            float fExactCenterY = rect.exactCenterY();
            float f19 = this.f343428t;
            float f26 = fExactCenterY - (f19 / 2.0f);
            rectF.top = f26;
            rectF.bottom = f26 + f19;
        }
    }

    public float c() {
        if (C() || B()) {
            return this.F + this.f343428t + this.G;
        }
        return 0.0f;
    }

    public final float d() {
        if (D()) {
            return this.f343408J + this.f343436x + this.K;
        }
        return 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i16;
        int i17;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i16 = this.Z) == 0) {
            return;
        }
        int iSaveLayerAlpha = i16 < 255 ? canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i16) : 0;
        Paint paint = this.P;
        paint.setColor(this.T);
        paint.setStyle(Paint.Style.FILL);
        ColorFilter colorFilter = this.f343420p0;
        if (colorFilter == null) {
            colorFilter = this.f343437x0;
        }
        paint.setColorFilter(colorFilter);
        RectF rectF = this.R;
        rectF.set(bounds);
        float f16 = this.f343411f;
        canvas.drawRoundRect(rectF, f16, f16, paint);
        if (this.f343413h > 0.0f) {
            paint.setColor(this.U);
            paint.setStyle(Paint.Style.STROKE);
            ColorFilter colorFilter2 = this.f343420p0;
            if (colorFilter2 == null) {
                colorFilter2 = this.f343437x0;
            }
            paint.setColorFilter(colorFilter2);
            float f17 = bounds.left;
            float f18 = this.f343413h / 2.0f;
            rectF.set(f17 + f18, bounds.top + f18, bounds.right - f18, bounds.bottom - f18);
            float f19 = this.f343411f - (this.f343413h / 2.0f);
            canvas.drawRoundRect(rectF, f19, f19, paint);
        }
        paint.setColor(this.V);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        float f26 = this.f343411f;
        canvas.drawRoundRect(rectF, f26, f26, paint);
        if (C()) {
            b(bounds, rectF);
            float f27 = rectF.left;
            float f28 = rectF.top;
            canvas.translate(f27, f28);
            this.f343424r.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f343424r.draw(canvas);
            canvas.translate(-f27, -f28);
        }
        if (B()) {
            b(bounds, rectF);
            float f29 = rectF.left;
            float f36 = rectF.top;
            canvas.translate(f29, f36);
            this.B.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.B.draw(canvas);
            canvas.translate(-f29, -f36);
        }
        if (this.f343435w1 && this.f343417n != null) {
            PointF pointF = this.S;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.f343417n;
            TextPaint textPaint = this.N;
            if (charSequence != null) {
                float fC = this.E + c() + this.H;
                if (y3.c.a(this) == 0) {
                    pointF.x = bounds.left + fC;
                    align = Paint.Align.LEFT;
                } else {
                    pointF.x = bounds.right - fC;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                Paint.FontMetrics fontMetrics = this.Q;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF.setEmpty();
            if (this.f343417n != null) {
                float fC2 = this.E + c() + this.H;
                float fD = this.L + d() + this.I;
                if (y3.c.a(this) == 0) {
                    rectF.left = bounds.left + fC2;
                    rectF.right = bounds.right - fD;
                } else {
                    rectF.left = bounds.left + fD;
                    rectF.right = bounds.right - fC2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            if (this.f343418o != null) {
                textPaint.drawableState = getState();
                this.f343418o.b(this.M, textPaint, this.f343419p);
            }
            textPaint.setTextAlign(align);
            boolean z16 = Math.round(e()) > Math.round(rectF.width());
            if (z16) {
                int iSave = canvas.save();
                canvas.clipRect(rectF);
                i17 = iSave;
            } else {
                i17 = 0;
            }
            CharSequence charSequenceEllipsize = this.f343417n;
            if (z16 && this.f343433v1 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, rectF.width(), this.f343433v1);
            }
            int i18 = i17;
            canvas.drawText(charSequenceEllipsize, 0, charSequenceEllipsize.length(), pointF.x, pointF.y, textPaint);
            if (z16) {
                canvas.restoreToCount(i18);
            }
        }
        if (D()) {
            rectF.setEmpty();
            if (D()) {
                float f37 = this.L + this.K;
                if (y3.c.a(this) == 0) {
                    float f38 = bounds.right - f37;
                    rectF.right = f38;
                    rectF.left = f38 - this.f343436x;
                } else {
                    float f39 = bounds.left + f37;
                    rectF.left = f39;
                    rectF.right = f39 + this.f343436x;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f46 = this.f343436x;
                float f47 = fExactCenterY - (f46 / 2.0f);
                rectF.top = f47;
                rectF.bottom = f47 + f46;
            }
            float f48 = rectF.left;
            float f49 = rectF.top;
            canvas.translate(f48, f49);
            this.f343432v.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f343432v.draw(canvas);
            canvas.translate(-f48, -f49);
        }
        if (this.Z < 255) {
            canvas.restoreToCount(iSaveLayerAlpha);
        }
    }

    public final float e() {
        if (!this.f343429t1) {
            return this.f343431u1;
        }
        CharSequence charSequence = this.f343417n;
        float fMeasureText = charSequence == null ? 0.0f : this.N.measureText(charSequence, 0, charSequence.length());
        this.f343431u1 = fMeasureText;
        this.f343429t1 = false;
        return fMeasureText;
    }

    public void g() {
        e eVar = (e) this.f343427s1.get();
        if (eVar != null) {
            Chip chip = (Chip) eVar;
            chip.f();
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.Z;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f343420p0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f343410e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.E + c() + this.H + e() + this.I + d() + this.L), this.f343438x1);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f343410e, this.f343411f);
        } else {
            outline.setRoundRect(bounds, this.f343411f);
        }
        outline.setAlpha(this.Z / 255.0f);
    }

    public final boolean h(int[] iArr, int[] iArr2) {
        boolean z16;
        boolean z17;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.f343409d;
        int colorForState = colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.T) : 0;
        boolean state = true;
        if (this.T != colorForState) {
            this.T = colorForState;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f343412g;
        int colorForState2 = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.U) : 0;
        if (this.U != colorForState2) {
            this.U = colorForState2;
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.f343425r1;
        int colorForState3 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.V) : 0;
        if (this.V != colorForState3) {
            this.V = colorForState3;
            if (this.f343423q1) {
                zOnStateChange = true;
            }
        }
        y9.c cVar = this.f343418o;
        int colorForState4 = (cVar == null || (colorStateList = cVar.f432939b) == null) ? 0 : colorStateList.getColorForState(iArr, this.W);
        if (this.W != colorForState4) {
            this.W = colorForState4;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 == null) {
            z16 = false;
        } else {
            for (int i16 : state2) {
                if (i16 == 16842912) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        }
        boolean z18 = z16 && this.f343441z;
        if (this.X == z18 || this.B == null) {
            z17 = false;
        } else {
            float fC = c();
            this.X = z18;
            if (fC != c()) {
                zOnStateChange = true;
                z17 = true;
            } else {
                z17 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList5 = this.f343440y0;
        int colorForState5 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.Y) : 0;
        if (this.Y != colorForState5) {
            this.Y = colorForState5;
            ColorStateList colorStateList6 = this.f343440y0;
            PorterDuff.Mode mode = this.f343415l1;
            this.f343437x0 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (f(this.f343424r)) {
            state |= this.f343424r.setState(iArr);
        }
        if (f(this.B)) {
            state |= this.B.setState(iArr);
        }
        if (f(this.f343432v)) {
            state |= this.f343432v.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z17) {
            g();
        }
        return state;
    }

    public void i(boolean z16) {
        if (this.f343441z != z16) {
            this.f343441z = z16;
            float fC = c();
            if (!z16 && this.X) {
                this.X = false;
            }
            float fC2 = c();
            invalidateSelf();
            if (fC != fC2) {
                g();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f343409d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f343412g;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        if (this.f343423q1) {
            ColorStateList colorStateList4 = this.f343425r1;
            if (colorStateList4 != null && colorStateList4.isStateful()) {
                return true;
            }
        }
        y9.c cVar = this.f343418o;
        if ((cVar == null || (colorStateList = cVar.f432939b) == null || !colorStateList.isStateful()) ? false : true) {
            return true;
        }
        if ((this.A && this.B != null && this.f343441z) || f(this.f343424r) || f(this.B)) {
            return true;
        }
        ColorStateList colorStateList5 = this.f343440y0;
        return colorStateList5 != null && colorStateList5.isStateful();
    }

    public void j(Drawable drawable) {
        if (this.B != drawable) {
            float fC = c();
            this.B = drawable;
            float fC2 = c();
            E(this.B);
            a(this.B);
            invalidateSelf();
            if (fC != fC2) {
                g();
            }
        }
    }

    public void k(boolean z16) {
        if (this.A != z16) {
            boolean zB = B();
            this.A = z16;
            boolean zB2 = B();
            if (zB != zB2) {
                if (zB2) {
                    a(this.B);
                } else {
                    E(this.B);
                }
                invalidateSelf();
                g();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void l(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f343424r;
        if (drawable3 != 0) {
            boolean z16 = drawable3 instanceof k;
            drawable2 = drawable3;
            if (z16) {
                ((l) ((k) drawable3)).getClass();
                drawable2 = null;
            }
        } else {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float fC = c();
            this.f343424r = drawable != null ? drawable.mutate() : null;
            float fC2 = c();
            E(drawable2);
            if (C()) {
                a(this.f343424r);
            }
            invalidateSelf();
            if (fC != fC2) {
                g();
            }
        }
    }

    public void m(float f16) {
        if (this.f343428t != f16) {
            float fC = c();
            this.f343428t = f16;
            float fC2 = c();
            invalidateSelf();
            if (fC != fC2) {
                g();
            }
        }
    }

    public void n(ColorStateList colorStateList) {
        if (this.f343426s != colorStateList) {
            this.f343426s = colorStateList;
            if (C()) {
                y3.b.h(this.f343424r, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void o(boolean z16) {
        if (this.f343422q != z16) {
            boolean zC = C();
            this.f343422q = z16;
            boolean zC2 = C();
            if (zC != zC2) {
                if (zC2) {
                    a(this.f343424r);
                } else {
                    E(this.f343424r);
                }
                invalidateSelf();
                g();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i16) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i16);
        if (C()) {
            zOnLayoutDirectionChanged |= this.f343424r.setLayoutDirection(i16);
        }
        if (B()) {
            zOnLayoutDirectionChanged |= this.B.setLayoutDirection(i16);
        }
        if (D()) {
            zOnLayoutDirectionChanged |= this.f343432v.setLayoutDirection(i16);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i16) {
        boolean zOnLevelChange = super.onLevelChange(i16);
        if (C()) {
            zOnLevelChange |= this.f343424r.setLevel(i16);
        }
        if (B()) {
            zOnLevelChange |= this.B.setLevel(i16);
        }
        if (D()) {
            zOnLevelChange |= this.f343432v.setLevel(i16);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        return h(iArr, this.f343421p1);
    }

    public void p(float f16) {
        if (this.f343413h != f16) {
            this.f343413h = f16;
            this.P.setStrokeWidth(f16);
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void q(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f343432v;
        if (drawable3 != 0) {
            boolean z16 = drawable3 instanceof k;
            drawable2 = drawable3;
            if (z16) {
                ((l) ((k) drawable3)).getClass();
                drawable2 = null;
            }
        } else {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float fD = d();
            this.f343432v = drawable != null ? drawable.mutate() : null;
            float fD2 = d();
            E(drawable2);
            if (D()) {
                a(this.f343432v);
            }
            invalidateSelf();
            if (fD != fD2) {
                g();
            }
        }
    }

    public void r(float f16) {
        if (this.K != f16) {
            this.K = f16;
            invalidateSelf();
            if (D()) {
                g();
            }
        }
    }

    public void s(float f16) {
        if (this.f343436x != f16) {
            this.f343436x = f16;
            invalidateSelf();
            if (D()) {
                g();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j16) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j16);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        if (this.Z != i16) {
            this.Z = i16;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f343420p0 != colorFilter) {
            this.f343420p0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f343440y0 != colorStateList) {
            this.f343440y0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f343415l1 != mode) {
            this.f343415l1 = mode;
            ColorStateList colorStateList = this.f343440y0;
            this.f343437x0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z16, boolean z17) {
        boolean visible = super.setVisible(z16, z17);
        if (C()) {
            visible |= this.f343424r.setVisible(z16, z17);
        }
        if (B()) {
            visible |= this.B.setVisible(z16, z17);
        }
        if (D()) {
            visible |= this.f343432v.setVisible(z16, z17);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public void t(float f16) {
        if (this.f343408J != f16) {
            this.f343408J = f16;
            invalidateSelf();
            if (D()) {
                g();
            }
        }
    }

    public void u(ColorStateList colorStateList) {
        if (this.f343434w != colorStateList) {
            this.f343434w = colorStateList;
            if (D()) {
                y3.b.h(this.f343432v, colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public void v(boolean z16) {
        if (this.f343430u != z16) {
            boolean zD = D();
            this.f343430u = z16;
            boolean zD2 = D();
            if (zD != zD2) {
                if (zD2) {
                    a(this.f343432v);
                } else {
                    E(this.f343432v);
                }
                invalidateSelf();
                g();
            }
        }
    }

    public void w(float f16) {
        if (this.G != f16) {
            float fC = c();
            this.G = f16;
            float fC2 = c();
            invalidateSelf();
            if (fC != fC2) {
                g();
            }
        }
    }

    public void x(float f16) {
        if (this.F != f16) {
            float fC = c();
            this.F = f16;
            float fC2 = c();
            invalidateSelf();
            if (fC != fC2) {
                g();
            }
        }
    }

    public void y(ColorStateList colorStateList) {
        if (this.f343414i != colorStateList) {
            this.f343414i = colorStateList;
            this.f343425r1 = this.f343423q1 ? z9.a.a(colorStateList) : null;
            onStateChange(getState());
        }
    }

    public void z(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (this.f343416m != charSequence) {
            this.f343416m = charSequence;
            this.f343417n = e4.b.c().d(charSequence);
            this.f343429t1 = true;
            invalidateSelf();
            g();
        }
    }
}
