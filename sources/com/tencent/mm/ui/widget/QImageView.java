package com.tencent.mm.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.PictureDrawable;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RemoteViews;
import com.tencent.mm.sdk.platformtools.m2;
import y45.i2;

@RemoteViews.RemoteView
/* loaded from: classes12.dex */
public class QImageView extends View {
    public static final Matrix.ScaleToFit[] C = {Matrix.ScaleToFit.FILL, Matrix.ScaleToFit.START, Matrix.ScaleToFit.CENTER, Matrix.ScaleToFit.END};
    public PaintFlagsDrawFilter A;
    public PaintFlagsDrawFilter B;

    /* renamed from: d, reason: collision with root package name */
    public Uri f197983d;

    /* renamed from: e, reason: collision with root package name */
    public int f197984e;

    /* renamed from: f, reason: collision with root package name */
    public Matrix f197985f;

    /* renamed from: g, reason: collision with root package name */
    public i2 f197986g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f197987h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f197988i;

    /* renamed from: m, reason: collision with root package name */
    public int f197989m;

    /* renamed from: n, reason: collision with root package name */
    public int f197990n;

    /* renamed from: o, reason: collision with root package name */
    public ColorFilter f197991o;

    /* renamed from: p, reason: collision with root package name */
    public int f197992p;

    /* renamed from: q, reason: collision with root package name */
    public int f197993q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f197994r;

    /* renamed from: s, reason: collision with root package name */
    public Drawable f197995s;

    /* renamed from: t, reason: collision with root package name */
    public int f197996t;

    /* renamed from: u, reason: collision with root package name */
    public int f197997u;

    /* renamed from: v, reason: collision with root package name */
    public int f197998v;

    /* renamed from: w, reason: collision with root package name */
    public Matrix f197999w;

    /* renamed from: x, reason: collision with root package name */
    public final RectF f198000x;

    /* renamed from: y, reason: collision with root package name */
    public final RectF f198001y;

    /* renamed from: z, reason: collision with root package name */
    public final Context f198002z;

    public QImageView(Context context) {
        super(context);
        this.f197984e = 0;
        this.f197987h = false;
        this.f197988i = false;
        this.f197989m = Integer.MAX_VALUE;
        this.f197990n = Integer.MAX_VALUE;
        this.f197992p = 255;
        this.f197993q = 256;
        this.f197994r = false;
        this.f197995s = null;
        this.f197996t = 0;
        this.f197999w = null;
        this.f198000x = new RectF();
        this.f198001y = new RectF();
        this.f198002z = context;
        h();
    }

    private void h() {
        this.f197985f = new Matrix();
        this.f197986g = i2.FIT_CENTER;
        this.A = new PaintFlagsDrawFilter(0, 3);
        this.B = new PaintFlagsDrawFilter(0, 0);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f197995s;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public final void e() {
        Drawable drawable = this.f197995s;
        if (drawable == null || !this.f197994r) {
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f197995s = drawableMutate;
        drawableMutate.setColorFilter(this.f197991o);
        this.f197995s.setAlpha((this.f197992p * this.f197993q) >> 8);
    }

    public final void g() {
        float f16;
        float f17;
        if (this.f197995s == null || !this.f197987h) {
            return;
        }
        int i16 = this.f197997u;
        int i17 = this.f197998v;
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        boolean z16 = (i16 < 0 || width == i16) && (i17 < 0 || height == i17);
        if (i16 <= 0 || i17 <= 0 || i2.FIT_XY == this.f197986g) {
            this.f197995s.setBounds(0, 0, width, height);
            this.f197999w = null;
            return;
        }
        this.f197995s.setBounds(0, 0, i16, i17);
        i2 i2Var = i2.MATRIX;
        i2 i2Var2 = this.f197986g;
        if (i2Var == i2Var2) {
            if (this.f197985f.isIdentity()) {
                this.f197999w = null;
                return;
            } else {
                this.f197999w = this.f197985f;
                return;
            }
        }
        if (z16) {
            this.f197999w = null;
            return;
        }
        if (i2.CENTER == i2Var2) {
            Matrix matrix = this.f197985f;
            this.f197999w = matrix;
            matrix.setTranslate((int) (((width - i16) * 0.5f) + 0.5f), (int) (((height - i17) * 0.5f) + 0.5f));
            return;
        }
        float f18 = 0.0f;
        if (i2.CENTER_CROP == i2Var2) {
            Matrix matrix2 = this.f197985f;
            this.f197999w = matrix2;
            if (i16 * height > width * i17) {
                f17 = height / i17;
                float f19 = (width - (i16 * f17)) * 0.5f;
                f16 = 0.0f;
                f18 = f19;
            } else {
                float f26 = width / i16;
                f16 = (height - (i17 * f26)) * 0.5f;
                f17 = f26;
            }
            matrix2.setScale(f17, f17);
            this.f197999w.postTranslate((int) (f18 + 0.5f), (int) (f16 + 0.5f));
            return;
        }
        if (i2.CENTER_INSIDE == i2Var2) {
            this.f197999w = this.f197985f;
            float fMin = (i16 > width || i17 > height) ? Math.min(width / i16, height / i17) : 1.0f;
            this.f197999w.setScale(fMin, fMin);
            this.f197999w.postTranslate((int) (((width - (i16 * fMin)) * 0.5f) + 0.5f), (int) (((height - (i17 * fMin)) * 0.5f) + 0.5f));
            return;
        }
        RectF rectF = this.f198000x;
        rectF.set(0.0f, 0.0f, i16, i17);
        RectF rectF2 = this.f198001y;
        rectF2.set(0.0f, 0.0f, width, height);
        Matrix matrix3 = this.f197985f;
        this.f197999w = matrix3;
        matrix3.setRectToRect(rectF, rectF2, C[this.f197986g.f429859d - 1]);
    }

    @Override // android.view.View
    public int getBaseline() {
        return -1;
    }

    public Drawable getDrawable() {
        return this.f197995s;
    }

    public Matrix getImageMatrix() {
        return this.f197985f;
    }

    public i2 getScaleType() {
        return this.f197986g;
    }

    public final void i() {
        Drawable drawable = this.f197995s;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (intrinsicWidth < 0) {
                intrinsicWidth = this.f197997u;
            }
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicHeight < 0) {
                intrinsicHeight = this.f197998v;
            }
            if (intrinsicWidth == this.f197997u && intrinsicHeight == this.f197998v) {
                return;
            }
            this.f197997u = intrinsicWidth;
            this.f197998v = intrinsicHeight;
            requestLayout();
        }
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (drawable == this.f197995s) {
            postInvalidate();
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public final int j(int i16, int i17, int i18) {
        int mode = View.MeasureSpec.getMode(i18);
        int size = View.MeasureSpec.getSize(i18);
        return mode != Integer.MIN_VALUE ? mode != 0 ? mode != 1073741824 ? i16 : size : Math.min(i16, i17) : Math.min(Math.min(i16, size), i17);
    }

    public final void k() throws Resources.NotFoundException {
        Resources resources;
        if (this.f197995s == null && (resources = getResources()) != null) {
            int i16 = this.f197984e;
            Drawable drawable = null;
            if (i16 != 0) {
                try {
                    drawable = resources.getDrawable(i16);
                } catch (Exception e16) {
                    m2.s("ImageView", "Unable to find resource: " + this.f197984e, e16);
                    this.f197983d = null;
                }
            } else if (this.f197983d == null) {
                return;
            }
            l(drawable);
        }
    }

    public final void l(Drawable drawable) {
        Drawable drawable2 = this.f197995s;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f197995s);
        }
        this.f197995s = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (drawable.isStateful()) {
                drawable.setState(getDrawableState());
            }
            drawable.setLevel(this.f197996t);
            this.f197997u = drawable.getIntrinsicWidth();
            this.f197998v = drawable.getIntrinsicHeight();
            e();
            g();
        }
    }

    @Override // android.view.View
    public int[] onCreateDrawableState(int i16) {
        return super.onCreateDrawableState(i16);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.setDrawFilter(this.A);
        super.onDraw(canvas);
        if (this.f197995s == null || this.f197997u == 0 || this.f197998v == 0) {
            return;
        }
        if (this.f197999w == null && getPaddingTop() == 0 && getPaddingLeft() == 0) {
            this.f197995s.draw(canvas);
        } else {
            int saveCount = canvas.getSaveCount();
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            Matrix matrix = this.f197999w;
            if (matrix != null) {
                canvas.concat(matrix);
            }
            this.f197995s.draw(canvas);
            canvas.restoreToCount(saveCount);
        }
        if (Build.VERSION.SDK_INT > 28) {
            canvas.setDrawFilter(this.B);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        this.f197987h = true;
        g();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r19, int r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 190
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.QImageView.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public boolean onSetAlpha(int i16) {
        if (getBackground() != null) {
            return false;
        }
        int i17 = i16 + (i16 >> 7);
        if (this.f197993q != i17) {
            this.f197993q = i17;
            this.f197994r = true;
            e();
        }
        return true;
    }

    public void setAdjustViewBounds(boolean z16) {
        this.f197988i = z16;
        if (z16) {
            setScaleType(i2.FIT_CENTER);
        }
    }

    public void setAlpha(int i16) {
        int i17 = i16 & 255;
        if (this.f197992p != i17) {
            this.f197992p = i17;
            this.f197994r = true;
            e();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public final void setColorFilter(int i16) {
        setColorFilter(new PorterDuffColorFilter(i16, PorterDuff.Mode.SRC_ATOP));
    }

    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new BitmapDrawable(this.f198002z.getResources(), bitmap));
    }

    public void setImageDrawable(Drawable drawable) {
        if (this.f197995s != drawable) {
            this.f197984e = 0;
            this.f197983d = null;
            l(drawable);
            postInvalidate();
        }
    }

    public void setImageLevel(int i16) {
        this.f197996t = i16;
        Drawable drawable = this.f197995s;
        if (drawable != null) {
            drawable.setLevel(i16);
            i();
        }
    }

    public void setImageMatrix(Matrix matrix) {
        if (matrix != null && matrix.isIdentity()) {
            matrix = null;
        }
        if ((matrix != null || this.f197985f.isIdentity()) && (matrix == null || this.f197985f.equals(matrix))) {
            return;
        }
        this.f197985f.set(matrix);
        g();
        invalidate();
    }

    public void setImageResource(int i16) throws Resources.NotFoundException {
        if (this.f197983d == null && this.f197984e == i16) {
            return;
        }
        l(null);
        this.f197984e = i16;
        this.f197983d = null;
        k();
        invalidate();
    }

    public void setImageURI(Uri uri) throws Resources.NotFoundException {
        if (this.f197984e == 0) {
            Uri uri2 = this.f197983d;
            if (uri2 == uri) {
                return;
            }
            if (uri != null && uri2 != null && uri.equals(uri2)) {
                return;
            }
        }
        l(null);
        this.f197984e = 0;
        this.f197983d = uri;
        k();
        invalidate();
    }

    @Override // android.view.View
    public void setLayerType(int i16, Paint paint) {
        if (!(getDrawable() instanceof PictureDrawable) || i16 == 1) {
            super.setLayerType(i16, paint);
        }
    }

    public void setMaxHeight(int i16) {
        this.f197990n = i16;
    }

    public void setMaxWidth(int i16) {
        this.f197989m = i16;
    }

    public void setScaleType(i2 i2Var) {
        i2Var.getClass();
        if (this.f197986g != i2Var) {
            this.f197986g = i2Var;
            setWillNotCacheDrawing(i2Var == i2.CENTER);
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setSelected(boolean z16) {
        super.setSelected(z16);
        i();
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return this.f197995s == drawable || super.verifyDrawable(drawable);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f197991o != colorFilter) {
            this.f197991o = colorFilter;
            this.f197994r = true;
            e();
            invalidate();
        }
    }

    public QImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.f198002z = context;
        h();
    }

    public QImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f197984e = 0;
        this.f197987h = false;
        this.f197988i = false;
        this.f197989m = Integer.MAX_VALUE;
        this.f197990n = Integer.MAX_VALUE;
        this.f197992p = 255;
        this.f197993q = 256;
        this.f197994r = false;
        this.f197995s = null;
        this.f197996t = 0;
        this.f197999w = null;
        this.f198000x = new RectF();
        this.f198001y = new RectF();
        this.f198002z = context;
        h();
        setAdjustViewBounds(false);
        setMaxWidth(Integer.MAX_VALUE);
        setMaxHeight(Integer.MAX_VALUE);
    }
}
