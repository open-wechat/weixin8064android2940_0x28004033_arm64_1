package s0;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: classes12.dex */
public class e extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public float f351262a;

    /* renamed from: c, reason: collision with root package name */
    public final RectF f351264c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f351265d;

    /* renamed from: e, reason: collision with root package name */
    public float f351266e;

    /* renamed from: h, reason: collision with root package name */
    public ColorStateList f351269h;

    /* renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f351270i;

    /* renamed from: j, reason: collision with root package name */
    public ColorStateList f351271j;

    /* renamed from: f, reason: collision with root package name */
    public boolean f351267f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f351268g = true;

    /* renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f351272k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f351263b = new Paint(5);

    public e(ColorStateList colorStateList, float f16) {
        this.f351262a = f16;
        b(colorStateList);
        this.f351264c = new RectF();
        this.f351265d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f351269h = colorStateList;
        this.f351263b.setColor(colorStateList.getColorForState(getState(), this.f351269h.getDefaultColor()));
    }

    public final void c(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        RectF rectF = this.f351264c;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        Rect rect2 = this.f351265d;
        rect2.set(rect);
        if (this.f351267f) {
            float fA = f.a(this.f351266e, this.f351262a, this.f351268g);
            float f16 = this.f351266e;
            float f17 = this.f351262a;
            if (this.f351268g) {
                f16 = (float) (f16 + ((1.0d - f.f351273a) * f17));
            }
            rect2.inset((int) Math.ceil(f16), (int) Math.ceil(fA));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z16;
        Paint paint = this.f351263b;
        if (this.f351270i == null || paint.getColorFilter() != null) {
            z16 = false;
        } else {
            paint.setColorFilter(this.f351270i);
            z16 = true;
        }
        RectF rectF = this.f351264c;
        float f16 = this.f351262a;
        canvas.drawRoundRect(rectF, f16, f16, paint);
        if (z16) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f351265d, this.f351262a);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f351271j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f351269h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        c(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f351269h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f351263b;
        boolean z16 = colorForState != paint.getColor();
        if (z16) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f351271j;
        if (colorStateList2 == null || (mode = this.f351272k) == null) {
            return z16;
        }
        this.f351270i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        this.f351263b.setAlpha(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f351263b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f351271j = colorStateList;
        this.f351270i = a(colorStateList, this.f351272k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f351272k = mode;
        this.f351270i = a(this.f351271j, mode);
        invalidateSelf();
    }
}
