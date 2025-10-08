package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import hh0.a;
import qn3.j;
import tw4.e0;
import tw4.f0;
import tw4.t8;
import y05.g;

/* loaded from: classes13.dex */
public class MultiTouchImageView extends ImageView implements f0 {
    public float A;
    public float B;
    public float C;
    public float D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public float I;

    /* renamed from: J */
    public float f186046J;
    public Paint K;
    public final Paint L;
    public float M;
    public float N;
    public boolean P;
    public boolean Q;
    public ImageView.ScaleType R;
    public final Rect S;
    public final Rect T;
    public final float[] U;
    public final q3 V;
    public float W;

    /* renamed from: d */
    public final Matrix f186047d;

    /* renamed from: e */
    public Matrix f186048e;

    /* renamed from: f */
    public final Matrix f186049f;

    /* renamed from: g */
    public final float[] f186050g;

    /* renamed from: h */
    public Bitmap f186051h;

    /* renamed from: i */
    public float f186052i;

    /* renamed from: m */
    public float f186053m;

    /* renamed from: n */
    public float f186054n;

    /* renamed from: o */
    public int f186055o;

    /* renamed from: p */
    public int f186056p;

    /* renamed from: p0 */
    public boolean f186057p0;

    /* renamed from: q */
    public float f186058q;

    /* renamed from: r */
    public Float f186059r;

    /* renamed from: s */
    public e0 f186060s;

    /* renamed from: t */
    public int f186061t;

    /* renamed from: u */
    public int f186062u;

    /* renamed from: v */
    public boolean f186063v;

    /* renamed from: w */
    public boolean f186064w;

    /* renamed from: x */
    public boolean f186065x;

    /* renamed from: x0 */
    public Drawable f186066x0;

    /* renamed from: y */
    public boolean f186067y;

    /* renamed from: z */
    public float f186068z;

    public MultiTouchImageView(Context context, int i16, int i17) {
        super(context);
        this.f186047d = new Matrix();
        this.f186048e = new Matrix();
        this.f186049f = new Matrix();
        this.f186050g = new float[9];
        this.f186051h = null;
        this.f186052i = 0.0f;
        this.f186053m = 0.0f;
        this.f186054n = 0.0f;
        this.f186063v = false;
        this.f186064w = false;
        this.f186065x = true;
        this.f186067y = false;
        this.f186068z = 2.0f;
        this.A = 0.75f;
        this.B = 20.0f;
        this.C = 0.0f;
        this.D = 1.0f;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = true;
        this.K = null;
        this.L = new Paint();
        this.M = 1.0f;
        this.N = 1.0f;
        this.P = true;
        this.Q = true;
        this.R = ImageView.ScaleType.MATRIX;
        this.S = new Rect();
        this.T = new Rect();
        this.U = new float[9];
        this.V = new q3();
        this.W = 1.0f;
        this.f186057p0 = false;
        this.f186056p = i17;
        this.f186055o = i16;
        t();
    }

    @Override // tw4.f0
    public void a(float f16, float f17, float f18) {
        float scale = getScale();
        if (this.E) {
            float f19 = this.f186052i;
            if (0.0f == f19) {
                f19 = this.B * this.W;
            }
            this.f186053m = f19;
        }
        float f26 = this.f186053m;
        if (f16 > f26 * 2.0f) {
            f16 = ((f16 - f26) * 0.1f) + (2.0f * f26);
        } else {
            float f27 = this.f186054n;
            if (f16 < f27) {
                f16 = f27;
            }
        }
        float f28 = f16 / scale;
        if (!this.f186057p0) {
            setImageMatrix(getImageViewMatrix());
            this.f186048e.postScale(f28, f28, f17, f18);
        }
        e0 e0Var = this.f186060s;
        if (e0Var != null) {
            ((j) e0Var).a(scale, f16);
        }
    }

    @Override // tw4.f0
    public float b(float f16, float f17) {
        float doubleTabScale = getDoubleTabScale();
        this.f186052i = doubleTabScale;
        v(doubleTabScale, f16, f17, 128.0f);
        return this.f186052i;
    }

    @Override // tw4.f0
    public void c(float f16, float f17) {
        this.f186048e.postTranslate(f16, f17);
        setImageMatrix(getImageViewMatrix());
        float[] fArr = new float[9];
        this.f186048e.getValues(fArr);
        m2.j("leex-test", "post translateX:%f translateY:%f", Float.valueOf(fArr[2]), Float.valueOf(fArr[5]));
    }

    @Override // tw4.f0
    public void d(float f16, float f17) {
        s();
        v(this.f186058q, f16, f17, 128.0f);
    }

    @Override // tw4.f0
    public void e(boolean z16) {
    }

    @Override // tw4.f0
    public void f() {
        this.f186059r = null;
        s();
    }

    @Override // tw4.f0
    public boolean g() {
        return this.F;
    }

    @Override // tw4.f0
    public float getDoubleTabScale() {
        float scaleRate = getScaleRate();
        float scaleWidth = getScaleWidth() * 0.7f > scaleRate ? getScaleWidth() : getScaleHeight() * 0.7f > scaleRate ? getScaleHeight() : getScaleRate() * this.f186068z;
        if (scaleWidth < 1.0d) {
            scaleWidth = 1.0f;
        }
        return scaleWidth > getMaxZoom() ? getMaxZoom() : scaleWidth;
    }

    @Override // tw4.f0
    public int getImageHeight() {
        return this.f186056p;
    }

    public Matrix getImageViewMatrix() {
        Matrix matrix = this.f186047d;
        Matrix matrix2 = this.f186049f;
        matrix2.set(matrix);
        matrix2.postConcat(this.f186048e);
        return matrix2;
    }

    @Override // tw4.f0
    public PointF getImageViewMatrixScale() {
        Matrix matrix = this.f186048e;
        float[] fArr = this.f186050g;
        matrix.getValues(fArr);
        return new PointF(fArr[0], fArr[4]);
    }

    @Override // tw4.f0
    public PointF getImageViewMatrixTranslation() {
        Matrix matrix = this.f186048e;
        float[] fArr = this.f186050g;
        matrix.getValues(fArr);
        return new PointF(fArr[2], fArr[5]);
    }

    @Override // tw4.f0
    public int getImageWidth() {
        return this.f186055o;
    }

    public float getMaxZoom() {
        return this.f186053m;
    }

    public float getMinZoom() {
        return this.f186054n;
    }

    public float getOriginScale() {
        return this.C;
    }

    public float getRealWidth() {
        return getScale() * getImageWidth();
    }

    @Override // tw4.f0
    public float getScale() {
        Matrix matrix = this.f186048e;
        float[] fArr = this.f186050g;
        matrix.getValues(fArr);
        s();
        float f16 = this.B * this.W;
        this.f186053m = f16;
        float f17 = this.f186058q * this.A;
        this.f186054n = f17;
        if (f16 < 1.0f) {
            this.f186053m = 1.0f;
        }
        if (f17 > 1.0f) {
            this.f186054n = 1.0f;
        }
        return fArr[0];
    }

    public float getScaleHeight() {
        return this.f186046J;
    }

    @Override // tw4.f0
    public float getScaleRate() {
        return this.f186058q;
    }

    public float getScaleWidth() {
        return this.I;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x009e  */
    @Override // tw4.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h() {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.base.MultiTouchImageView.h():void");
    }

    @Override // tw4.f0
    public void i() {
        this.f186048e.reset();
        s();
        a(this.f186058q, 0.0f, 0.0f);
        h();
    }

    @Override // tw4.f0
    public boolean j() {
        return this.G;
    }

    @Override // tw4.f0
    public PointF l(PointF pointF, int i16, int i17) {
        if (pointF == null) {
            return null;
        }
        float[] fArr = {pointF.x * this.f186055o, pointF.y * ((int) (((r1 * 1.0f) * i17) / i16))};
        Matrix imageViewMatrix = getImageViewMatrix();
        if (imageViewMatrix == null) {
            return null;
        }
        float[] fArr2 = new float[2];
        imageViewMatrix.mapPoints(fArr2, fArr);
        return new PointF(fArr2[0], fArr2[1]);
    }

    @Override // tw4.f0
    public PointF m(PointF pointF) {
        float[] fArr = {pointF.x, pointF.y};
        Matrix imageViewMatrix = getImageViewMatrix();
        PointF pointF2 = null;
        if (imageViewMatrix != null) {
            Matrix matrix = new Matrix();
            if (imageViewMatrix.invert(matrix)) {
                float[] fArr2 = new float[2];
                matrix.mapPoints(fArr2, fArr);
                pointF2 = new PointF(fArr2[0], fArr2[1]);
            } else {
                m2.e("MicroMsg.MultiTouchImageView", "invertMapPoint invert matrix failed", null);
            }
        }
        if (pointF2 != null) {
            float f16 = pointF2.x;
            int i16 = this.f186055o;
            pointF2.x = f16 / i16;
            pointF2.y /= this.f186056p;
            m2.j("MicroMsg.MultiTouchImageView", "convertScreenToImageCoordinate screenCoordinate: %s, imageCoordinate: %s, imageWidth: %s, imageHeight: %s", pointF, pointF2, Integer.valueOf(i16), Integer.valueOf(this.f186056p));
        }
        return pointF2;
    }

    @Override // tw4.f0
    public void n(float f16, boolean z16) {
        this.P = z16;
        this.M = f16;
        invalidate();
    }

    @Override // tw4.f0
    public void o() {
        if (this.E && 0.0f == this.f186052i) {
            this.f186052i = getDoubleTabScale();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        int i16 = configuration.orientation;
        if (i16 == 1 || i16 == 2) {
            this.f186063v = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0119  */
    @Override // android.widget.ImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r19) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.base.MultiTouchImageView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || !keyEvent.isTracking() || keyEvent.isCanceled() || getScale() <= 1.0f) {
            return super.onKeyUp(i16, keyEvent);
        }
        a(1.0f, this.f186061t / 2.0f, this.f186062u / 2.0f);
        h();
        return true;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (this.f186061t == View.MeasureSpec.getSize(i16) && this.f186062u == View.MeasureSpec.getSize(i17)) {
            this.f186064w = false;
        } else {
            this.f186064w = true;
        }
        this.f186061t = View.MeasureSpec.getSize(i16);
        this.f186062u = View.MeasureSpec.getSize(i17);
        if (!this.f186063v) {
            this.f186063v = true;
            t();
        }
        if (this.f186064w && this.f186065x) {
            i();
        }
    }

    @Override // tw4.f0
    public void p(float f16, float f17, float f18) {
        v(f16, f17, f18, 128.0f);
    }

    @Override // tw4.f0
    public void r(int i16, int i17) {
        this.f186055o = i16;
        this.f186056p = i17;
    }

    public final void s() {
        float f16;
        int i16;
        Float f17 = this.f186059r;
        if (f17 != null) {
            this.f186058q = f17.floatValue();
            return;
        }
        int i17 = this.f186061t;
        float f18 = 2.2f;
        if (i17 == 0 || (i16 = this.f186062u) == 0) {
            f16 = 1.8f;
        } else {
            f16 = i16 / i17;
            if (f16 < 1.5f) {
                f18 = 2.5f;
            }
        }
        int i18 = this.f186055o;
        float f19 = i17 / i18;
        this.I = f19;
        int i19 = this.f186062u;
        int i26 = this.f186056p;
        float f26 = i19 / i26;
        this.f186046J = f26;
        boolean z16 = ((float) i18) > ((float) i26) * f18;
        this.F = z16;
        boolean z17 = ((float) i26) > ((float) i18) * f18;
        this.G = z17;
        this.F = z16 && i18 > i17;
        this.G = z17 && i26 > i19;
        float f27 = i26 / i18;
        if (f27 <= f16 || f27 > f18) {
            this.f186058q = f19 * this.D;
            this.Q = true;
        } else {
            this.f186058q = f26 * this.D;
            this.Q = false;
        }
    }

    @Override // tw4.f0
    public void setAnimationScale(float f16) {
        this.N = f16;
    }

    @Override // tw4.f0
    public void setBitmapPlaceHolder(Bitmap bitmap) {
        setImageBitmap(bitmap);
    }

    @Override // tw4.f0
    public void setCanRefresh(boolean z16) {
        this.f186065x = z16;
    }

    @Override // tw4.f0
    public void setCustomScaleRate(Float f16) {
        this.f186059r = f16;
        if (f16 != null) {
            this.f186058q = f16.floatValue();
        }
    }

    public void setCustomScaleType(ImageView.ScaleType scaleType) {
        this.R = scaleType;
    }

    public void setDoubleTabScaleLimit(float f16) {
        if (Float.compare(f16, 0.0f) < 0) {
            m2.s("MicroMsg.MultiTouchImageView", "double tab scale limit is less than 0.0, change nothing, return", null);
        } else {
            this.f186068z = f16;
        }
    }

    public void setDoubleTabZoomToNormal(boolean z16) {
    }

    public void setEnableHorLongBmpMode(boolean z16) {
        this.H = z16;
    }

    public void setGifDrawable(Drawable drawable) {
        this.f186057p0 = true;
        this.f186066x0 = drawable;
        setImageDrawable(drawable);
    }

    public void setGifPath(String str) {
        this.f186057p0 = true;
        try {
            Drawable drawableA = g.a(str, str);
            this.f186066x0 = drawableA;
            setImageDrawable(drawableA);
            Drawable drawable = this.f186066x0;
            if (drawable != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = this.f186066x0.getIntrinsicHeight();
                this.f186055o = intrinsicWidth;
                this.f186056p = intrinsicHeight;
            }
        } catch (Exception unused) {
            this.f186057p0 = false;
        }
    }

    public void setImageBackgroundColor(int i16) {
        if (Color.alpha(i16) == 0) {
            this.K = null;
        } else {
            Paint paint = new Paint(1);
            this.K = paint;
            paint.setStyle(Paint.Style.FILL);
            this.K.setColor(i16);
        }
        this.L.setAntiAlias(true);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        if (this.f186067y) {
            m2.e("MicroMsg.MultiTouchImageView", "ignore setImageBitmap for has set uhd image", null);
            return;
        }
        this.f186057p0 = false;
        this.f186051h = bitmap;
        this.f186063v = false;
        super.setImageBitmap(bitmap);
        Drawable drawable = getDrawable();
        if (!(drawable instanceof BitmapDrawable) || bitmap == null) {
            return;
        }
        ((BitmapDrawable) drawable).setTargetDensity(bitmap.getDensity());
    }

    public void setImageHeight(int i16) {
        this.f186056p = i16;
    }

    @Override // tw4.f0
    public void setImageViewMatrix(Matrix matrix) {
        float f16;
        e0 e0Var;
        Matrix imageViewMatrix = getImageViewMatrix();
        float[] fArr = this.f186050g;
        float f17 = 0.0f;
        if (imageViewMatrix != null) {
            imageViewMatrix.getValues(fArr);
            f16 = fArr[0];
        } else {
            f16 = 0.0f;
        }
        this.f186048e.reset();
        this.f186048e.set(matrix);
        Matrix matrix2 = this.f186048e;
        if (matrix2 != null) {
            matrix2.getValues(fArr);
            f17 = fArr[0];
        }
        setImageMatrix(getImageViewMatrix());
        if (f17 == f16 || (e0Var = this.f186060s) == null) {
            return;
        }
        ((j) e0Var).a(f16, f17);
    }

    public void setImageWidth(int i16) {
        this.f186055o = i16;
    }

    public void setMaxZoomDoubleTab(boolean z16) {
        this.E = z16;
    }

    @Override // tw4.f0
    public void setMaxZoomLimit(float f16) {
        if (Float.compare(f16, 1.0f) < 0) {
            m2.s("MicroMsg.MultiTouchImageView", "max scale limit is less than 1.0, change nothing, return", null);
        } else {
            this.B = f16;
        }
    }

    public void setMinZoomLimit(float f16) {
        if (Float.compare(f16, 1.0f) > 0) {
            m2.s("MicroMsg.MultiTouchImageView", "min scale limit is greater than 1.0, change nothing, return", null);
        } else if (Float.compare(f16, 0.0f) < 0) {
            m2.s("MicroMsg.MultiTouchImageView", "min scale limit is less than 0.0, change nothing, return", null);
        } else {
            this.A = f16;
        }
    }

    @Override // tw4.f0
    public void setOnZoomScaleChangedListener(e0 e0Var) {
        this.f186060s = e0Var;
    }

    public void setOriginScale(float f16) {
        this.C = f16;
    }

    public void setUhdImageBitmap(Bitmap bitmap) {
        if (this.f186051h == null) {
            m2.e("MicroMsg.MultiTouchImageView", "setUhdImageBitmap hd image is null", null);
            setImageBitmap(bitmap);
            this.f186067y = true;
            return;
        }
        this.f186067y = true;
        this.f186057p0 = false;
        float width = (r0.getWidth() * 1.0f) / bitmap.getWidth();
        this.f186051h = bitmap;
        float[] fArr = new float[9];
        this.f186048e.getValues(fArr);
        float f16 = fArr[2];
        float f17 = fArr[5];
        float f18 = fArr[0];
        Matrix matrix = new Matrix();
        this.f186048e = matrix;
        matrix.postScale(width, width);
        this.f186048e.postScale(f18, f18);
        this.f186048e.postTranslate(f16, f17);
        setImageMatrix(getImageViewMatrix());
        super.setImageBitmap(bitmap);
        Drawable drawable = getDrawable();
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).setTargetDensity(bitmap.getDensity());
        }
    }

    public final void t() {
        setScaleType(this.R);
        float f16 = getContext().getResources().getDisplayMetrics().widthPixels / 720.0f;
        if (f16 > 1.0f) {
            this.W = f16;
        }
        i();
    }

    public void u(float f16) {
        if (getScale() < this.f186053m && getScale() > this.f186054n) {
            if (this.f186051h != null || this.f186057p0) {
                if (this.f186066x0 == null && this.f186057p0) {
                    return;
                }
                this.f186048e.postScale(f16, f16, this.f186061t / 2.0f, this.f186062u / 2.0f);
                setImageMatrix(getImageViewMatrix());
            }
        }
    }

    public void v(float f16, float f17, float f18, float f19) {
        float scale = (f16 - getScale()) / f19;
        this.V.post(new t8(this, f19, System.currentTimeMillis(), getScale(), scale, f17, f18));
    }

    public MultiTouchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f186047d = new Matrix();
        this.f186048e = new Matrix();
        this.f186049f = new Matrix();
        this.f186050g = new float[9];
        this.f186051h = null;
        this.f186052i = 0.0f;
        this.f186053m = 0.0f;
        this.f186054n = 0.0f;
        this.f186063v = false;
        this.f186064w = false;
        this.f186065x = true;
        this.f186067y = false;
        this.f186068z = 2.0f;
        this.A = 0.75f;
        this.B = 20.0f;
        this.C = 0.0f;
        this.D = 1.0f;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = true;
        this.K = null;
        this.L = new Paint();
        this.M = 1.0f;
        this.N = 1.0f;
        this.P = true;
        this.Q = true;
        this.R = ImageView.ScaleType.MATRIX;
        this.S = new Rect();
        this.T = new Rect();
        this.U = new float[9];
        this.V = new q3();
        this.W = 1.0f;
        this.f186057p0 = false;
        this.f186056p = 0;
        this.f186055o = 0;
        t();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f261595y);
        try {
            setImageBackgroundColor(typedArrayObtainStyledAttributes.getColor(0, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
