package v9;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* loaded from: classes12.dex */
public abstract class d extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Paint f380264a;

    /* renamed from: e, reason: collision with root package name */
    public float f380268e;

    /* renamed from: f, reason: collision with root package name */
    public int f380269f;

    /* renamed from: g, reason: collision with root package name */
    public int f380270g;

    /* renamed from: h, reason: collision with root package name */
    public int f380271h;

    /* renamed from: i, reason: collision with root package name */
    public int f380272i;

    /* renamed from: j, reason: collision with root package name */
    public ColorStateList f380273j;

    /* renamed from: k, reason: collision with root package name */
    public int f380274k;

    /* renamed from: m, reason: collision with root package name */
    public float f380276m;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f380265b = new Rect();

    /* renamed from: c, reason: collision with root package name */
    public final RectF f380266c = new RectF();

    /* renamed from: d, reason: collision with root package name */
    public final c f380267d = new c(this, null);

    /* renamed from: l, reason: collision with root package name */
    public boolean f380275l = true;

    public d() {
        Paint paint = new Paint(1);
        this.f380264a = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z16 = this.f380275l;
        Rect rect = this.f380265b;
        Paint paint = this.f380264a;
        if (z16) {
            copyBounds(rect);
            float fHeight = this.f380268e / rect.height();
            paint.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{x3.b.g(this.f380269f, this.f380274k), x3.b.g(this.f380270g, this.f380274k), x3.b.g(x3.b.i(this.f380270g, 0), this.f380274k), x3.b.g(x3.b.i(this.f380272i, 0), this.f380274k), x3.b.g(this.f380272i, this.f380274k), x3.b.g(this.f380271h, this.f380274k)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP));
            this.f380275l = false;
        }
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        RectF rectF = this.f380266c;
        copyBounds(rect);
        rectF.set(rect);
        rectF.left += strokeWidth;
        rectF.top += strokeWidth;
        rectF.right -= strokeWidth;
        rectF.bottom -= strokeWidth;
        canvas.save();
        canvas.rotate(this.f380276m, rectF.centerX(), rectF.centerY());
        canvas.drawOval(rectF, paint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f380267d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f380268e > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int iRound = Math.round(this.f380268e);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f380273j;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f380275l = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f380273j;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f380274k)) != this.f380274k) {
            this.f380275l = true;
            this.f380274k = colorForState;
        }
        if (this.f380275l) {
            invalidateSelf();
        }
        return this.f380275l;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        this.f380264a.setAlpha(i16);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f380264a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
