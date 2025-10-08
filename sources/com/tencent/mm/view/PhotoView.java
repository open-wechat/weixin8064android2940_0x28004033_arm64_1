package com.tencent.mm.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.tencent.mm.sdk.platformtools.m2;
import s65.a3;
import s65.b3;
import s65.c3;
import s65.e3;
import s65.f3;
import s65.h3;
import s65.w2;
import s65.x2;
import s65.y2;
import s65.z2;

/* loaded from: classes14.dex */
public class PhotoView extends AppCompatImageView {
    public boolean A;
    public boolean B;
    public boolean C;
    public float D;
    public float E;
    public int F;
    public int G;
    public float H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public RectF f200060J;
    public RectF K;
    public RectF L;
    public RectF M;
    public RectF N;
    public PointF P;
    public PointF Q;
    public PointF R;
    public final h3 S;
    public RectF T;
    public Info U;
    public long V;
    public Runnable W;

    /* renamed from: f, reason: collision with root package name */
    public int f200061f;

    /* renamed from: g, reason: collision with root package name */
    public float f200062g;

    /* renamed from: h, reason: collision with root package name */
    public int f200063h;

    /* renamed from: i, reason: collision with root package name */
    public int f200064i;

    /* renamed from: l1, reason: collision with root package name */
    public final GestureDetector.OnGestureListener f200065l1;

    /* renamed from: m, reason: collision with root package name */
    public int f200066m;

    /* renamed from: n, reason: collision with root package name */
    public Matrix f200067n;

    /* renamed from: o, reason: collision with root package name */
    public Matrix f200068o;

    /* renamed from: p, reason: collision with root package name */
    public Matrix f200069p;

    /* renamed from: p0, reason: collision with root package name */
    public View.OnLongClickListener f200070p0;

    /* renamed from: p1, reason: collision with root package name */
    public final Rect f200071p1;

    /* renamed from: q, reason: collision with root package name */
    public Matrix f200072q;

    /* renamed from: r, reason: collision with root package name */
    public View.OnClickListener f200073r;

    /* renamed from: s, reason: collision with root package name */
    public ImageView.ScaleType f200074s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f200075t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f200076u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f200077v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f200078w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f200079x;

    /* renamed from: x0, reason: collision with root package name */
    public final ScaleGestureDetector.OnScaleGestureListener f200080x0;

    /* renamed from: y, reason: collision with root package name */
    public boolean f200081y;

    /* renamed from: y0, reason: collision with root package name */
    public final Runnable f200082y0;

    /* renamed from: z, reason: collision with root package name */
    public boolean f200083z;

    public PhotoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f200063h = 0;
        this.f200064i = 0;
        this.f200066m = 500;
        this.f200067n = new Matrix();
        this.f200068o = new Matrix();
        this.f200069p = new Matrix();
        this.f200072q = new Matrix();
        this.E = 1.0f;
        this.f200060J = new RectF();
        this.K = new RectF();
        this.L = new RectF();
        this.M = new RectF();
        this.N = new RectF();
        this.P = new PointF();
        this.Q = new PointF();
        this.R = new PointF();
        this.S = new h3(this);
        new w2(this);
        this.f200080x0 = new x2(this);
        this.f200082y0 = new y2(this);
        this.f200065l1 = new z2(this);
        this.f200071p1 = new Rect();
        x();
    }

    public static void p(PhotoView photoView) {
        if (photoView.f200078w) {
            return;
        }
        RectF rectF = photoView.f200060J;
        RectF rectF2 = photoView.L;
        RectF rectF3 = photoView.N;
        float f16 = rectF.left;
        float f17 = rectF2.left;
        if (f16 <= f17) {
            f16 = f17;
        }
        float f18 = rectF.right;
        float f19 = rectF2.right;
        if (f18 >= f19) {
            f18 = f19;
        }
        if (f16 > f18) {
            rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
            return;
        }
        float f26 = rectF.top;
        float f27 = rectF2.top;
        if (f26 <= f27) {
            f26 = f27;
        }
        float f28 = rectF.bottom;
        float f29 = rectF2.bottom;
        if (f28 >= f29) {
            f28 = f29;
        }
        if (f26 > f28) {
            rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            rectF3.set(f16, f26, f18, f28);
        }
    }

    public static int v(Drawable drawable) {
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicHeight <= 0) {
            intrinsicHeight = drawable.getMinimumHeight();
        }
        return intrinsicHeight <= 0 ? drawable.getBounds().height() : intrinsicHeight;
    }

    public static int w(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = drawable.getMinimumWidth();
        }
        return intrinsicWidth <= 0 ? drawable.getBounds().width() : intrinsicWidth;
    }

    public final void A() {
        Drawable drawable = getDrawable();
        this.K.set(0.0f, 0.0f, w(drawable), v(drawable));
        this.f200067n.set(this.f200069p);
        this.f200067n.mapRect(this.K);
        this.H = this.K.width() / 2.0f;
        this.I = this.K.height() / 2.0f;
        this.E = 1.0f;
        this.F = 0;
        this.G = 0;
        this.f200068o.reset();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i16) {
        if (this.f200075t) {
            return true;
        }
        return r(i16);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i16) {
        if (this.f200075t) {
            return true;
        }
        return s(i16);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.save();
        RectF rectF = this.T;
        if (rectF != null) {
            canvas.clipRect(rectF);
        }
        super.draw(canvas);
        canvas.restore();
    }

    public int getAnimaDuring() {
        return this.f200061f;
    }

    public long getDefaultAnimDuring() {
        return 200L;
    }

    public Info getInfo() {
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        getGlobalVisibleRect(rect2);
        Rect rect3 = this.f200071p1;
        if (!rect3.isEmpty() && rect2.bottom - getHeight() < rect3.top) {
            rect2.top = rect2.bottom - getHeight();
        }
        int i16 = (int) (rect2.left + 0.5f);
        int i17 = (int) (rect2.top + 0.5f);
        RectF rectF = this.L;
        rect.set(((int) rectF.left) + i16, ((int) rectF.top) + i17, i16 + ((int) rectF.right), i17 + ((int) rectF.bottom));
        return new Info(rect, this.L, this.f200060J, this.K, this.P, this.E, this.D, this.f200074s, this.f200071p1);
    }

    public float getMaxScale() {
        return this.f200062g;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i16, int i17) {
        if (!this.f200076u) {
            super.onMeasure(i16, i17);
            return;
        }
        Drawable drawable = getDrawable();
        int iW = w(drawable);
        int iV = v(drawable);
        int size = View.MeasureSpec.getSize(i16);
        int size2 = View.MeasureSpec.getSize(i17);
        int mode = View.MeasureSpec.getMode(i16);
        int mode2 = View.MeasureSpec.getMode(i17);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        int i18 = layoutParams.width;
        if (i18 != -1 ? mode != 1073741824 && (mode != Integer.MIN_VALUE || iW <= size) : mode == 0) {
            size = iW;
        }
        int i19 = layoutParams.height;
        if (i19 != -1 ? mode2 != 1073741824 && (mode2 != Integer.MIN_VALUE || iV <= size2) : mode2 == 0) {
            size2 = iV;
        }
        if (this.f200081y) {
            float f16 = iW;
            float f17 = iV;
            float f18 = size;
            float f19 = size2;
            if (f16 / f17 != f18 / f19) {
                float f26 = f19 / f17;
                float f27 = f18 / f16;
                if (f26 >= f27) {
                    f26 = f27;
                }
                if (i18 != -1) {
                    size = (int) (f16 * f26);
                }
                if (i19 != -1) {
                    size2 = (int) (f17 * f26);
                }
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        m2.j("PhotoView", "[onSizeChanged] w:%s, h:%s, oldw:%s, oldh:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
        this.f200060J.set(0.0f, 0.0f, i16, i17);
        this.P.set(i16 / 2, i17 / 2);
        if (this.f200077v) {
            return;
        }
        this.f200077v = true;
        y();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public boolean r(float f16) {
        if (this.L.width() <= this.f200060J.width()) {
            return false;
        }
        if (f16 >= 0.0f || Math.round(this.L.left) - f16 < this.f200060J.left) {
            return f16 <= 0.0f || ((float) Math.round(this.L.right)) - f16 > this.f200060J.right;
        }
        return false;
    }

    public boolean s(float f16) {
        if (this.L.height() <= this.f200060J.height()) {
            return false;
        }
        if (f16 >= 0.0f || Math.round(this.L.top) - f16 < this.f200060J.top) {
            return f16 <= 0.0f || ((float) Math.round(this.L.bottom)) - f16 > this.f200060J.bottom;
        }
        return false;
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z16) {
        super.setAdjustViewBounds(z16);
        this.f200081y = z16;
    }

    public void setAnimaDuring(int i16) {
        this.f200061f = i16;
    }

    public void setGlobalVisibleView(View view) {
        view.getGlobalVisibleRect(this.f200071p1);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        boolean z16 = false;
        if (drawable == null) {
            this.f200076u = false;
            return;
        }
        if ((drawable.getIntrinsicHeight() > 0 && drawable.getIntrinsicWidth() > 0) || ((drawable.getMinimumWidth() > 0 && drawable.getMinimumHeight() > 0) || (drawable.getBounds().width() > 0 && drawable.getBounds().height() > 0))) {
            z16 = true;
        }
        if (z16) {
            if (!this.f200076u) {
                this.f200076u = true;
            }
            y();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i16) throws Resources.NotFoundException {
        Drawable drawable;
        try {
            drawable = getResources().getDrawable(i16);
        } catch (Exception unused) {
            drawable = null;
        }
        setImageDrawable(drawable);
    }

    public void setInterpolator(Interpolator interpolator) {
        this.S.f352492s.f352386a = interpolator;
    }

    public void setMaxAnimFromWaiteTime(int i16) {
        this.f200066m = i16;
    }

    public void setMaxScale(float f16) {
        this.f200062g = f16;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.f200073r = onClickListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f200070p0 = onLongClickListener;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX || scaleType == this.f200074s) {
            return;
        }
        this.f200074s = scaleType;
        if (this.f200079x) {
            y();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t(android.graphics.RectF r12) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.view.PhotoView.t(android.graphics.RectF):void");
    }

    public final void u() {
        this.f200069p.set(this.f200067n);
        this.f200069p.postConcat(this.f200068o);
        setImageMatrix(this.f200069p);
        this.f200068o.mapRect(this.L, this.K);
        this.B = this.L.width() > this.f200060J.width();
        this.C = this.L.height() > this.f200060J.height();
    }

    public final void x() {
        super.setScaleType(ImageView.ScaleType.MATRIX);
        if (this.f200074s == null) {
            this.f200074s = ImageView.ScaleType.CENTER_INSIDE;
        }
        new GestureDetector(getContext(), this.f200065l1);
        new ScaleGestureDetector(getContext(), this.f200080x0);
        float f16 = getResources().getDisplayMetrics().density;
        this.f200063h = (int) (30.0f * f16);
        this.f200064i = (int) (f16 * 140.0f);
        this.f200061f = 200;
        this.f200062g = 3.0f;
    }

    public final void y() {
        if (this.f200076u && this.f200077v) {
            RectF rectF = this.T;
            if (rectF != null) {
                rectF.setEmpty();
            }
            this.f200067n.reset();
            this.f200068o.reset();
            this.f200069p.reset();
            this.f200072q.reset();
            this.f200083z = false;
            Drawable drawable = getDrawable();
            int width = getWidth();
            int height = getHeight();
            int iW = w(drawable);
            int iV = v(drawable);
            float f16 = iW;
            float f17 = iV;
            this.K.set(0.0f, 0.0f, f16, f17);
            int i16 = (width - iW) / 2;
            int i17 = (height - iV) / 2;
            float f18 = iW > width ? width / f16 : 1.0f;
            float f19 = iV > height ? height / f17 : 1.0f;
            if (f18 >= f19) {
                f18 = f19;
            }
            this.f200067n.reset();
            this.f200067n.postTranslate(i16, i17);
            Matrix matrix = this.f200067n;
            PointF pointF = this.P;
            matrix.postScale(f18, f18, pointF.x, pointF.y);
            this.f200067n.mapRect(this.K);
            this.H = this.K.width() / 2.0f;
            this.I = this.K.height() / 2.0f;
            this.Q.set(this.P);
            this.R.set(this.Q);
            u();
            switch (a3.f352338a[this.f200074s.ordinal()]) {
                case 1:
                    if (this.f200076u && this.f200077v) {
                        Drawable drawable2 = getDrawable();
                        int iW2 = w(drawable2);
                        int iV2 = v(drawable2);
                        float f26 = iW2;
                        if (f26 > this.f200060J.width() || iV2 > this.f200060J.height()) {
                            float fWidth = f26 / this.L.width();
                            float fHeight = iV2 / this.L.height();
                            if (fWidth <= fHeight) {
                                fWidth = fHeight;
                            }
                            this.E = fWidth;
                            Matrix matrix2 = this.f200068o;
                            PointF pointF2 = this.P;
                            matrix2.postScale(fWidth, fWidth, pointF2.x, pointF2.y);
                            u();
                            A();
                            break;
                        }
                    }
                    break;
                case 2:
                    if (this.L.width() < this.f200060J.width() || this.L.height() < this.f200060J.height()) {
                        float fWidth2 = this.f200060J.width() / this.L.width();
                        float fHeight2 = this.f200060J.height() / this.L.height();
                        if (fWidth2 <= fHeight2) {
                            fWidth2 = fHeight2;
                        }
                        this.E = fWidth2;
                        Matrix matrix3 = this.f200068o;
                        PointF pointF3 = this.P;
                        matrix3.postScale(fWidth2, fWidth2, pointF3.x, pointF3.y);
                        u();
                        A();
                        break;
                    }
                    break;
                case 3:
                    if (this.L.width() > this.f200060J.width() || this.L.height() > this.f200060J.height()) {
                        float fWidth3 = this.f200060J.width() / this.L.width();
                        float fHeight3 = this.f200060J.height() / this.L.height();
                        if (fWidth3 >= fHeight3) {
                            fWidth3 = fHeight3;
                        }
                        this.E = fWidth3;
                        Matrix matrix4 = this.f200068o;
                        PointF pointF4 = this.P;
                        matrix4.postScale(fWidth3, fWidth3, pointF4.x, pointF4.y);
                        u();
                        A();
                        break;
                    }
                    break;
                case 4:
                    z();
                    break;
                case 5:
                    z();
                    float f27 = -this.L.top;
                    this.f200068o.postTranslate(0.0f, f27);
                    u();
                    A();
                    this.G = (int) (this.G + f27);
                    break;
                case 6:
                    z();
                    float f28 = this.f200060J.bottom - this.L.bottom;
                    this.G = (int) (this.G + f28);
                    this.f200068o.postTranslate(0.0f, f28);
                    u();
                    A();
                    break;
                case 7:
                    float fWidth4 = this.f200060J.width() / this.L.width();
                    float fHeight4 = this.f200060J.height() / this.L.height();
                    Matrix matrix5 = this.f200068o;
                    PointF pointF5 = this.P;
                    matrix5.postScale(fWidth4, fHeight4, pointF5.x, pointF5.y);
                    u();
                    A();
                    break;
            }
            this.f200079x = true;
            if (this.U != null && System.currentTimeMillis() - this.V < this.f200066m) {
                Info info = this.U;
                if (this.f200079x) {
                    this.f200068o.reset();
                    u();
                    this.E = 1.0f;
                    this.F = 0;
                    this.G = 0;
                    this.f200071p1.set(info.f200089i);
                    Info info2 = getInfo();
                    RectF rectF2 = info.f200085e;
                    float fWidth5 = rectF2.width() / info2.f200085e.width();
                    float fHeight5 = rectF2.height() / info2.f200085e.height();
                    if (fWidth5 >= fHeight5) {
                        fWidth5 = fHeight5;
                    }
                    RectF rectF3 = info.f200084d;
                    float fWidth6 = rectF3.left + (rectF3.width() / 2.0f);
                    float fHeight6 = rectF3.top + (rectF3.height() / 2.0f);
                    RectF rectF4 = info2.f200084d;
                    float fWidth7 = rectF4.left + (rectF4.width() / 2.0f);
                    float fHeight7 = rectF4.top + (rectF4.height() / 2.0f);
                    this.f200068o.reset();
                    float f29 = fWidth6 - fWidth7;
                    float f36 = fHeight6 - fHeight7;
                    this.f200068o.postTranslate(f29, f36);
                    this.f200068o.postScale(fWidth5, fWidth5, fWidth6, fHeight6);
                    Matrix matrix6 = this.f200068o;
                    float f37 = info.f200091n;
                    matrix6.postRotate(f37, fWidth6, fHeight6);
                    u();
                    this.Q.set(fWidth6, fHeight6);
                    this.R.set(fWidth6, fHeight6);
                    h3 h3Var = this.S;
                    h3Var.f352489p = 0;
                    h3Var.f352490q = 0;
                    h3Var.f352481e.startScroll(0, 0, (int) (-f29), (int) (-f36), h3Var.f352493t.f200061f);
                    PhotoView photoView = h3Var.f352493t;
                    h3Var.f352483g.startScroll((int) (fWidth5 * 10000.0f), 0, (int) ((1.0f - fWidth5) * 10000.0f), 0, photoView.f200061f);
                    int i18 = (int) f37;
                    h3Var.f352485i.startScroll(i18, 0, 0 - i18, 0, photoView.f200061f);
                    RectF rectF5 = info.f200086f;
                    if (rectF5.width() < rectF2.width() || rectF5.height() < rectF2.height()) {
                        float fWidth8 = rectF5.width() / rectF2.width();
                        float fHeight8 = rectF5.height() / rectF2.height();
                        if (fWidth8 > 1.0f) {
                            fWidth8 = 1.0f;
                        }
                        if (fHeight8 > 1.0f) {
                            fHeight8 = 1.0f;
                        }
                        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_START;
                        ImageView.ScaleType scaleType2 = info.f200092o;
                        b3 f3Var = scaleType2 == scaleType ? new f3(this) : scaleType2 == ImageView.ScaleType.FIT_END ? new c3(this) : new e3(this);
                        h3Var.f352484h.startScroll((int) (fWidth8 * 10000.0f), (int) (fHeight8 * 10000.0f), (int) ((1.0f - fWidth8) * 10000.0f), (int) ((1.0f - fHeight8) * 10000.0f), this.f200061f / 3);
                        h3Var.f352486m = f3Var;
                        Matrix matrix7 = this.f200072q;
                        RectF rectF6 = this.L;
                        matrix7.setScale(fWidth8, fHeight8, (rectF6.left + rectF6.right) / 2.0f, f3Var.a());
                        Matrix matrix8 = this.f200072q;
                        RectF rectF7 = h3Var.f352491r;
                        matrix8.mapRect(rectF7, this.L);
                        this.T = rectF7;
                    }
                    h3Var.f352480d = true;
                    photoView.post(h3Var);
                } else {
                    this.U = info;
                    this.V = System.currentTimeMillis();
                }
            }
            this.U = null;
        }
    }

    public final void z() {
        if (this.L.width() < this.f200060J.width()) {
            float fWidth = this.f200060J.width() / this.L.width();
            this.E = fWidth;
            Matrix matrix = this.f200068o;
            PointF pointF = this.P;
            matrix.postScale(fWidth, fWidth, pointF.x, pointF.y);
            u();
            A();
        }
    }

    /* loaded from: classes12.dex */
    public static class Info implements Parcelable {
        public static final Parcelable.Creator<Info> CREATOR = new a();

        /* renamed from: d, reason: collision with root package name */
        public final RectF f200084d;

        /* renamed from: e, reason: collision with root package name */
        public final RectF f200085e;

        /* renamed from: f, reason: collision with root package name */
        public final RectF f200086f;

        /* renamed from: g, reason: collision with root package name */
        public final RectF f200087g;

        /* renamed from: h, reason: collision with root package name */
        public final PointF f200088h;

        /* renamed from: i, reason: collision with root package name */
        public final Rect f200089i;

        /* renamed from: m, reason: collision with root package name */
        public final float f200090m;

        /* renamed from: n, reason: collision with root package name */
        public final float f200091n;

        /* renamed from: o, reason: collision with root package name */
        public final ImageView.ScaleType f200092o;

        public Info(Rect rect, RectF rectF, RectF rectF2, RectF rectF3, PointF pointF, float f16, float f17, ImageView.ScaleType scaleType, Rect rect2) {
            RectF rectF4 = new RectF();
            this.f200084d = rectF4;
            RectF rectF5 = new RectF();
            this.f200085e = rectF5;
            RectF rectF6 = new RectF();
            this.f200086f = rectF6;
            RectF rectF7 = new RectF();
            this.f200087g = rectF7;
            PointF pointF2 = new PointF();
            this.f200088h = pointF2;
            Rect rect3 = new Rect();
            this.f200089i = rect3;
            rectF4.set(rect);
            rectF5.set(rectF);
            rectF6.set(rectF2);
            this.f200090m = f16;
            this.f200092o = scaleType;
            this.f200091n = f17;
            rectF7.set(rectF3);
            pointF2.set(pointF);
            rect3.set(rect2);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Info{mRect=" + this.f200084d + ", mImgRect=" + this.f200085e + ", mWidgetRect=" + this.f200086f + ", mBaseRect=" + this.f200087g + ", mScale=" + this.f200090m + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeParcelable(this.f200084d, i16);
            parcel.writeParcelable(this.f200085e, i16);
            parcel.writeParcelable(this.f200086f, i16);
            parcel.writeParcelable(this.f200087g, i16);
            parcel.writeParcelable(this.f200088h, i16);
            parcel.writeParcelable(this.f200089i, i16);
            parcel.writeFloat(this.f200090m);
            parcel.writeFloat(this.f200091n);
            ImageView.ScaleType scaleType = this.f200092o;
            parcel.writeInt(scaleType == null ? -1 : scaleType.ordinal());
        }

        public Info(Parcel parcel) {
            this.f200084d = new RectF();
            this.f200085e = new RectF();
            this.f200086f = new RectF();
            this.f200087g = new RectF();
            this.f200088h = new PointF();
            this.f200089i = new Rect();
            this.f200084d = (RectF) parcel.readParcelable(RectF.class.getClassLoader());
            this.f200085e = (RectF) parcel.readParcelable(RectF.class.getClassLoader());
            this.f200086f = (RectF) parcel.readParcelable(RectF.class.getClassLoader());
            this.f200087g = (RectF) parcel.readParcelable(RectF.class.getClassLoader());
            this.f200088h = (PointF) parcel.readParcelable(PointF.class.getClassLoader());
            this.f200089i = (Rect) parcel.readParcelable(Rect.class.getClassLoader());
            this.f200090m = parcel.readFloat();
            this.f200091n = parcel.readFloat();
            int i16 = parcel.readInt();
            this.f200092o = i16 == -1 ? null : ImageView.ScaleType.values()[i16];
        }
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f200063h = 0;
        this.f200064i = 0;
        this.f200066m = 500;
        this.f200067n = new Matrix();
        this.f200068o = new Matrix();
        this.f200069p = new Matrix();
        this.f200072q = new Matrix();
        this.E = 1.0f;
        this.f200060J = new RectF();
        this.K = new RectF();
        this.L = new RectF();
        this.M = new RectF();
        this.N = new RectF();
        this.P = new PointF();
        this.Q = new PointF();
        this.R = new PointF();
        this.S = new h3(this);
        new w2(this);
        this.f200080x0 = new x2(this);
        this.f200082y0 = new y2(this);
        this.f200065l1 = new z2(this);
        this.f200071p1 = new Rect();
        x();
    }
}
