package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView;
import com.tencent.mm.graphics.ui.WxBaseImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.y8;
import com.tencent.mm.sdk.platformtools.z;
import qy1.d;
import tw4.ca;
import tw4.da;
import tw4.e0;
import tw4.ea;
import tw4.f0;
import vs4.c;

/* loaded from: classes13.dex */
public class WxImageView extends WxBaseImageView implements f0 {

    /* renamed from: y0, reason: collision with root package name */
    public static Boolean f186144y0;
    public final Matrix A;
    public final Matrix B;
    public final Matrix C;
    public float D;
    public float E;
    public float F;
    public Float G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f186145J;
    public boolean K;
    public boolean L;
    public final boolean M;
    public float N;
    public float P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public float V;
    public float W;

    /* renamed from: p0, reason: collision with root package name */
    public final q3 f186146p0;

    /* renamed from: x0, reason: collision with root package name */
    public float f186147x0;

    public WxImageView(Context context) {
        super(context, null);
        this.A = new Matrix();
        this.B = new Matrix();
        this.C = new Matrix();
        this.D = 0.0f;
        this.E = 0.0f;
        this.K = false;
        this.L = false;
        this.M = true;
        this.N = 2.0f;
        this.P = 20.0f;
        this.Q = false;
        this.R = false;
        this.S = false;
        this.T = true;
        this.U = false;
        this.f186146p0 = new q3();
        this.f186147x0 = 1.0f;
    }

    @Override // tw4.f0
    public void a(float f16, float f17, float f18) {
        float scale = getScale();
        if (this.Q) {
            float f19 = this.D;
            if (0.0f == f19) {
                f19 = this.P * this.f186147x0;
            }
            this.E = f19;
        }
        float f26 = this.E;
        float f27 = 2.0f * f26;
        if (f16 > f27) {
            f16 = ((f16 - f26) * 0.1f) + f27;
        } else if (f16 < 0.0f) {
            f16 = 0.0f;
        }
        float f28 = f16 / scale;
        this.B.postScale(f28, f28, f17, f18);
        w((this.T && this.R) ? false : true, true ^ this.S);
    }

    @Override // tw4.f0
    public float b(float f16, float f17) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            return subsamplingScaleImageView.doubleTapZoom(f16, f17);
        }
        return 0.0f;
    }

    @Override // tw4.f0
    public void c(float f16, float f17) {
        this.B.postTranslate(f16, f17);
    }

    @Override // tw4.f0
    public void d(float f16, float f17) {
        v();
        float scale = (this.F - getScale()) / 128.0f;
        float scale2 = getScale();
        this.f186146p0.post(new da(this, 128.0f, System.currentTimeMillis(), scale2, scale, f16, f17));
    }

    @Override // tw4.f0
    public void e(boolean z16) {
    }

    @Override // tw4.f0
    public void f() {
        this.G = null;
        v();
    }

    @Override // tw4.f0
    public boolean g() {
        return this.R;
    }

    public int getContentLeft() {
        if (!this.K) {
            return 0;
        }
        float f16 = this.F;
        int i16 = (int) ((this.I - (this.f64221h * f16)) / 2.0f);
        int i17 = i16 >= 0 ? i16 : 0;
        m2.j("MicroMsg.WxImageView", "scaleRate: %f, imageWidth: %d, viewWidth: %d, left: %d", Float.valueOf(f16), Integer.valueOf(this.f64221h), Integer.valueOf(this.I), Integer.valueOf(i17));
        return i17;
    }

    public int getContentTop() {
        if (!this.K) {
            return 0;
        }
        int imageHeight = (int) ((this.f186145J - (this.F * getImageHeight())) / 2.0f);
        int i16 = imageHeight >= 0 ? imageHeight : 0;
        m2.j("MicroMsg.WxImageView", "scaleRate: %f, imageHeight: %d, viewHeight: %d, top: %d", Float.valueOf(this.F), Integer.valueOf(getImageHeight()), Integer.valueOf(this.f186145J), Integer.valueOf(i16));
        return i16;
    }

    @Override // tw4.f0
    public float getDoubleTabScale() {
        float scaleRate = getScaleRate();
        float scaleWidth = getScaleWidth() * 0.7f > scaleRate ? getScaleWidth() : getScaleHeight() * 0.7f > scaleRate ? getScaleHeight() : getScaleRate() * this.N;
        if (scaleWidth < 1.0d) {
            scaleWidth = 1.0f;
        }
        return scaleWidth > getMaxZoom() ? getMaxZoom() : scaleWidth;
    }

    @Override // tw4.f0
    public int getImageHeight() {
        int i16 = this.H;
        return (i16 == 90 || i16 == 270) ? this.f64221h : this.f64222i;
    }

    @Override // tw4.f0
    public Matrix getImageMatrix() {
        Matrix matrix = this.A;
        Matrix matrix2 = this.C;
        matrix2.set(matrix);
        matrix2.postConcat(this.B);
        return matrix2;
    }

    public Matrix getImageViewMatrix() {
        Matrix matrix = this.A;
        Matrix matrix2 = this.C;
        matrix2.set(matrix);
        matrix2.postConcat(this.B);
        return matrix2;
    }

    @Override // com.tencent.mm.graphics.ui.WxBaseImageView, tw4.f0
    public PointF getImageViewMatrixScale() {
        return super.getImageViewMatrixScale();
    }

    @Override // com.tencent.mm.graphics.ui.WxBaseImageView, tw4.f0
    public PointF getImageViewMatrixTranslation() {
        return super.getImageViewMatrixTranslation();
    }

    @Override // tw4.f0
    public int getImageWidth() {
        int i16 = this.H;
        return (i16 == 90 || i16 == 270) ? this.f64222i : this.f64221h;
    }

    public float getMaxZoom() {
        return this.E;
    }

    public float getMinZoom() {
        return 0.0f;
    }

    @Override // com.tencent.mm.graphics.ui.WxBaseImageView, tw4.f0
    public float getScale() {
        return super.getScale();
    }

    public float getScaleHeight() {
        return this.W;
    }

    @Override // tw4.f0
    public float getScaleRate() {
        return this.F;
    }

    public float getScaleWidth() {
        return this.V;
    }

    @Override // tw4.f0
    public void h() {
        w((this.T && this.R) ? false : true, true ^ this.S);
    }

    public void i() {
        this.B.reset();
        v();
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.resetSize();
        }
        a(this.F, 0.0f, 0.0f);
    }

    @Override // tw4.f0
    public boolean j() {
        return this.S;
    }

    @Override // tw4.f0
    public PointF l(PointF pointF, int i16, int i17) {
        if (pointF == null) {
            return null;
        }
        float[] fArr = {pointF.x * getImageWidth(), pointF.y * ((int) (((1.0f * r1) * i17) / i16))};
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            return subsamplingScaleImageView.mapPoint(fArr);
        }
        return null;
    }

    @Override // tw4.f0
    public PointF m(PointF pointF) {
        int imageWidth = getImageWidth();
        int imageHeight = getImageHeight();
        float[] fArr = {pointF.x, pointF.y};
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        PointF pointFInvertMapPoint = subsamplingScaleImageView != null ? subsamplingScaleImageView.invertMapPoint(fArr) : null;
        if (pointFInvertMapPoint != null) {
            pointFInvertMapPoint.x /= imageWidth;
            pointFInvertMapPoint.y /= imageHeight;
            m2.j("MicroMsg.WxImageView", "convertScreenToImageCoordinate screenCoordinate: %s, imageCoordinate: %s, imageWidth: %s, imageHeight: %s", pointF, pointFInvertMapPoint, Integer.valueOf(imageWidth), Integer.valueOf(imageHeight));
        }
        return pointFInvertMapPoint;
    }

    @Override // tw4.f0
    public void n(float f16, boolean z16) {
        this.f64219f.setAnimationProgress(f16, z16);
    }

    @Override // tw4.f0
    public void o() {
        if (this.Q && 0.0f == this.D) {
            this.D = getDoubleTabScale();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        int i16 = configuration.orientation;
        if (i16 == 1 || i16 == 2) {
            this.K = false;
        }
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
        a(1.0f, this.I / 2.0f, this.f186145J / 2.0f);
        return true;
    }

    @Override // com.tencent.mm.graphics.ui.WxBaseImageView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (this.I == View.MeasureSpec.getSize(i16) && this.f186145J == View.MeasureSpec.getSize(i17)) {
            this.L = false;
        } else {
            this.L = true;
        }
        this.I = View.MeasureSpec.getSize(i16);
        this.f186145J = View.MeasureSpec.getSize(i17);
        if (!this.K) {
            this.K = true;
            float f16 = getContext().getResources().getDisplayMetrics().widthPixels / 720.0f;
            if (f16 > 1.0f) {
                this.f186147x0 = f16;
            }
            i();
        }
        if (this.L && this.M) {
            i();
        }
    }

    @Override // tw4.f0
    public void p(float f16, float f17, float f18) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.zoomToWithAnimation(f16, f17, f18);
        }
    }

    @Override // com.tencent.mm.graphics.ui.WxBaseImageView
    public void setAllowInterceptTouchEvent(boolean z16) {
        super.setAllowInterceptTouchEvent(z16);
    }

    @Override // tw4.f0
    public void setAnimationScale(float f16) {
        this.f64219f.setAnimationScale(f16);
    }

    @Override // tw4.f0
    public void setBitmapPlaceHolder(Bitmap bitmap) {
        this.f64219f.setCustomPlaceHolderBitmap(bitmap);
    }

    @Override // com.tencent.mm.graphics.ui.WxBaseImageView, tw4.f0
    public void setCanRefresh(boolean z16) {
        super.setCanRefresh(z16);
    }

    @Override // com.tencent.mm.graphics.ui.WxBaseImageView, tw4.f0
    public void setCustomScaleRate(Float f16) {
        if (f16 == null) {
            f();
        } else {
            this.G = f16;
            super.setCustomScaleRate(f16);
        }
    }

    public void setDoubleTabScaleLimit(float f16) {
        if (Float.compare(f16, 0.0f) < 0) {
            m2.s("MicroMsg.WxImageView", "double tab scale limit is less than 0.0, change nothing, return", null);
        } else {
            this.N = f16;
        }
    }

    public void setDoubleTabZoomToNormal(boolean z16) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.setDoubleTabZoomToNormal(z16);
        }
    }

    public void setEnableHorLongBmpMode(boolean z16) {
        this.T = z16;
    }

    public void setImageHeight(int i16) {
        this.f64222i = i16;
    }

    @Override // com.tencent.mm.graphics.ui.WxBaseImageView, tw4.f0
    public void setImageViewMatrix(Matrix matrix) {
        super.setImageViewMatrix(matrix);
    }

    public void setImageWidth(int i16) {
        this.f64221h = i16;
    }

    public void setMaxZoomDoubleTab(boolean z16) {
        this.Q = z16;
    }

    @Override // tw4.f0
    public void setMaxZoomLimit(float f16) {
        if (Float.compare(f16, 1.0f) < 0) {
            m2.s("MicroMsg.WxImageView", "max scale limit is less than 1.0, change nothing, return", null);
        } else {
            this.P = f16;
        }
    }

    public void setMinZoomLimit(float f16) {
        if (Float.compare(f16, 1.0f) > 0) {
            m2.s("MicroMsg.WxImageView", "min scale limit is greater than 1.0, change nothing, return", null);
        } else if (Float.compare(f16, 0.0f) < 0) {
            m2.s("MicroMsg.WxImageView", "min scale limit is less than 0.0, change nothing, return", null);
        }
    }

    @Override // tw4.f0
    public void setOnZoomScaleChangedListener(e0 e0Var) {
        if (e0Var != null) {
            super.setOnZoomScaleChangedListener(new ea(this, e0Var));
        } else {
            super.setOnZoomScaleChangedListener((SubsamplingScaleImageView.OnStateChangedListener) null);
        }
    }

    public void setOrientation(int i16) {
        this.H = i16;
        v();
    }

    public final void v() {
        float f16;
        int i16;
        Float f17 = this.G;
        if (f17 != null) {
            this.F = f17.floatValue();
            return;
        }
        int imageWidth = getImageWidth();
        int imageHeight = getImageHeight();
        int i17 = this.I;
        float f18 = 2.2f;
        if (i17 == 0 || (i16 = this.f186145J) == 0) {
            f16 = 1.8f;
        } else {
            f16 = i16 / i17;
            if (f16 < 1.5d) {
                f18 = 2.5f;
            }
        }
        float f19 = imageWidth;
        float f26 = i17 / f19;
        this.V = f26;
        int i18 = this.f186145J;
        float f27 = imageHeight;
        float f28 = i18 / f27;
        this.W = f28;
        boolean z16 = f19 > f27 * f18;
        this.R = z16;
        boolean z17 = f27 > f19 * f18;
        this.S = z17;
        this.R = z16 && imageWidth > i17;
        this.S = z17 && imageHeight > i18;
        float f29 = f27 / f19;
        if (f29 <= f16 || f29 > f18) {
            this.F = f26;
            this.f64219f.setFitWidth(true);
        } else {
            this.F = f28;
            this.f64219f.setFitWidth(false);
        }
        if (this.S && this.U) {
            this.F = this.W;
            this.f64219f.setFitWidth(false);
        }
        m2.j("MicroMsg.WxImageView", "imgWidth:%s, imgHeight:%s, viewWidth:%s, viewHeight:%s, verticalLong:%b, horizontalLong:%b, scale:%s, viewScale:%s, scaleRate:%s", Integer.valueOf(imageWidth), Integer.valueOf(imageHeight), Integer.valueOf(this.I), Integer.valueOf(this.f186145J), Boolean.valueOf(this.S), Boolean.valueOf(this.R), Float.valueOf(f29), Float.valueOf(f16), Float.valueOf(this.F));
        setScaleRate(this.F);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void w(boolean r7, boolean r8) {
        /*
            r6 = this;
            android.graphics.Matrix r0 = r6.getImageViewMatrix()
            android.graphics.RectF r1 = new android.graphics.RectF
            int r2 = r6.f64221h
            float r2 = (float) r2
            int r3 = r6.f64222i
            float r3 = (float) r3
            r4 = 0
            r1.<init>(r4, r4, r2, r3)
            r0.mapRect(r1)
            float r0 = r1.height()
            float r2 = r1.width()
            r3 = 1073741824(0x40000000, float:2.0)
            if (r8 == 0) goto L3b
            int r8 = r6.f186145J
            float r8 = (float) r8
            int r5 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r5 >= 0) goto L2b
            float r8 = r8 - r0
            float r8 = r8 / r3
            float r0 = r1.top
            goto L39
        L2b:
            float r0 = r1.top
            int r5 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r5 <= 0) goto L33
            float r8 = -r0
            goto L50
        L33:
            float r0 = r1.bottom
            int r5 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r5 >= 0) goto L4f
        L39:
            float r8 = r8 - r0
            goto L50
        L3b:
            float r8 = r1.top
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 <= 0) goto L43
            float r8 = -r8
            goto L50
        L43:
            float r8 = r1.bottom
            int r0 = r6.f186145J
            float r0 = (float) r0
            int r5 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r5 >= 0) goto L4f
            float r8 = r0 - r8
            goto L50
        L4f:
            r8 = r4
        L50:
            if (r7 == 0) goto L6f
            int r7 = r6.I
            float r7 = (float) r7
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 >= 0) goto L5e
            float r7 = r7 - r2
            float r7 = r7 / r3
            float r0 = r1.left
            goto L6c
        L5e:
            float r0 = r1.left
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 <= 0) goto L66
            float r4 = -r0
            goto L82
        L66:
            float r0 = r1.right
            int r2 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r2 >= 0) goto L82
        L6c:
            float r4 = r7 - r0
            goto L82
        L6f:
            float r7 = r1.left
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 <= 0) goto L77
            float r4 = -r7
            goto L82
        L77:
            float r7 = r1.right
            int r0 = r6.I
            float r0 = (float) r0
            int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r2 >= 0) goto L82
            float r4 = r0 - r7
        L82:
            r6.c(r4, r8)
            android.graphics.Matrix r7 = r6.getImageViewMatrix()
            r7.mapRect(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.base.WxImageView.w(boolean, boolean):void");
    }

    public final void x() {
        if (f186144y0 == null) {
            try {
                int i16 = z.f182623h;
                if (d.g().i("clicfg_wximageview_open_hardware", (((i16 == 788529167 || i16 == 788529166) || c.a()) || y8.a(z.f182623h)) ? 1 : 0, false, true) > 0) {
                    m2.j("MicroMsg.WxImageView", "openHardWare!!", null);
                    f186144y0 = Boolean.TRUE;
                } else {
                    f186144y0 = Boolean.FALSE;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.WxImageView", e16, "wximageview openHardWare", new Object[0]);
                f186144y0 = Boolean.FALSE;
            }
        }
        setOpenHardware(f186144y0.booleanValue());
        k(new ca(this));
    }

    public void y(float f16, float f17) {
        float translationX = getTranslationX();
        float translationY = getTranslationY();
        float f18 = f16 + translationX;
        setTranslationX(f18);
        float f19 = f17 + translationY;
        setTranslationY(f19);
        m2.j("MicroMsg.WxImageView", "translate x: %f, y: %f, x + dx: %f, y + dy: %f", Float.valueOf(translationX), Float.valueOf(translationY), Float.valueOf(f18), Float.valueOf(f19));
    }

    public WxImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A = new Matrix();
        this.B = new Matrix();
        this.C = new Matrix();
        this.D = 0.0f;
        this.E = 0.0f;
        this.K = false;
        this.L = false;
        this.M = true;
        this.N = 2.0f;
        this.P = 20.0f;
        this.Q = false;
        this.R = false;
        this.S = false;
        this.T = true;
        this.U = false;
        this.f186146p0 = new q3();
        this.f186147x0 = 1.0f;
        x();
    }

    public WxImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.A = new Matrix();
        this.B = new Matrix();
        this.C = new Matrix();
        this.D = 0.0f;
        this.E = 0.0f;
        this.K = false;
        this.L = false;
        this.M = true;
        this.N = 2.0f;
        this.P = 20.0f;
        this.Q = false;
        this.R = false;
        this.S = false;
        this.T = true;
        this.U = false;
        this.f186146p0 = new q3();
        this.f186147x0 = 1.0f;
        x();
    }
}
