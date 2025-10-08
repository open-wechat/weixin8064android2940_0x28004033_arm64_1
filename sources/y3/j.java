package y3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* loaded from: classes10.dex */
public abstract class j extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f428835a;

    /* renamed from: b, reason: collision with root package name */
    public final int f428836b;

    /* renamed from: e, reason: collision with root package name */
    public final BitmapShader f428839e;

    /* renamed from: g, reason: collision with root package name */
    public float f428841g;

    /* renamed from: k, reason: collision with root package name */
    public boolean f428845k;

    /* renamed from: l, reason: collision with root package name */
    public int f428846l;

    /* renamed from: m, reason: collision with root package name */
    public int f428847m;

    /* renamed from: c, reason: collision with root package name */
    public final int f428837c = 119;

    /* renamed from: d, reason: collision with root package name */
    public final Paint f428838d = new Paint(3);

    /* renamed from: f, reason: collision with root package name */
    public final Matrix f428840f = new Matrix();

    /* renamed from: h, reason: collision with root package name */
    public final Rect f428842h = new Rect();

    /* renamed from: i, reason: collision with root package name */
    public final RectF f428843i = new RectF();

    /* renamed from: j, reason: collision with root package name */
    public boolean f428844j = true;

    public j(Resources resources, Bitmap bitmap) {
        this.f428836b = 160;
        if (resources != null) {
            this.f428836b = resources.getDisplayMetrics().densityDpi;
        }
        this.f428835a = bitmap;
        if (bitmap == null) {
            this.f428847m = -1;
            this.f428846l = -1;
            this.f428839e = null;
        } else {
            int i16 = this.f428836b;
            this.f428846l = bitmap.getScaledWidth(i16);
            this.f428847m = bitmap.getScaledHeight(i16);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f428839e = new BitmapShader(bitmap, tileMode, tileMode);
        }
    }

    public abstract void a(int i16, int i17, int i18, Rect rect, Rect rect2);

    public void b(boolean z16) {
        this.f428845k = z16;
        this.f428844j = true;
        if (!z16) {
            c(0.0f);
            return;
        }
        this.f428841g = Math.min(this.f428847m, this.f428846l) / 2;
        this.f428838d.setShader(this.f428839e);
        invalidateSelf();
    }

    public void c(float f16) {
        if (this.f428841g == f16) {
            return;
        }
        this.f428845k = false;
        boolean z16 = f16 > 0.05f;
        Paint paint = this.f428838d;
        if (z16) {
            paint.setShader(this.f428839e);
        } else {
            paint.setShader(null);
        }
        this.f428841g = f16;
        invalidateSelf();
    }

    public void d() {
        if (this.f428844j) {
            boolean z16 = this.f428845k;
            Rect rect = this.f428842h;
            if (z16) {
                int iMin = Math.min(this.f428846l, this.f428847m);
                a(this.f428837c, iMin, iMin, getBounds(), this.f428842h);
                int iMin2 = Math.min(rect.width(), rect.height());
                rect.inset(Math.max(0, (rect.width() - iMin2) / 2), Math.max(0, (rect.height() - iMin2) / 2));
                this.f428841g = iMin2 * 0.5f;
            } else {
                a(this.f428837c, this.f428846l, this.f428847m, getBounds(), this.f428842h);
            }
            RectF rectF = this.f428843i;
            rectF.set(rect);
            BitmapShader bitmapShader = this.f428839e;
            if (bitmapShader != null) {
                Matrix matrix = this.f428840f;
                matrix.setTranslate(rectF.left, rectF.top);
                float fWidth = rectF.width();
                Bitmap bitmap = this.f428835a;
                matrix.preScale(fWidth / bitmap.getWidth(), rectF.height() / bitmap.getHeight());
                bitmapShader.setLocalMatrix(matrix);
                this.f428838d.setShader(bitmapShader);
            }
            this.f428844j = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f428835a;
        if (bitmap == null) {
            return;
        }
        d();
        Paint paint = this.f428838d;
        if (paint.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f428842h, paint);
            return;
        }
        RectF rectF = this.f428843i;
        float f16 = this.f428841g;
        canvas.drawRoundRect(rectF, f16, f16, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f428838d.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f428838d.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f428847m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f428846l;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        if (this.f428837c == 119 && !this.f428845k && (bitmap = this.f428835a) != null && !bitmap.hasAlpha() && this.f428838d.getAlpha() >= 255) {
            if (!(this.f428841g > 0.05f)) {
                return -1;
            }
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f428845k) {
            this.f428841g = Math.min(this.f428847m, this.f428846l) / 2;
        }
        this.f428844j = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        Paint paint = this.f428838d;
        if (i16 != paint.getAlpha()) {
            paint.setAlpha(i16);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f428838d.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z16) {
        this.f428838d.setDither(z16);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z16) {
        this.f428838d.setFilterBitmap(z16);
        invalidateSelf();
    }
}
