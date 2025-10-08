package com.tencent.mm.media.camera.view.control;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import fm0.h;
import fm0.i;
import is4.a;

/* loaded from: classes9.dex */
public class CameraFocusView extends View implements i {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f64893d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f64894e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f64895f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f64896g;

    /* renamed from: h, reason: collision with root package name */
    public long f64897h;

    /* renamed from: i, reason: collision with root package name */
    public int f64898i;

    /* renamed from: m, reason: collision with root package name */
    public int f64899m;

    /* renamed from: n, reason: collision with root package name */
    public int f64900n;

    /* renamed from: o, reason: collision with root package name */
    public int f64901o;

    /* renamed from: p, reason: collision with root package name */
    public int f64902p;

    /* renamed from: q, reason: collision with root package name */
    public int f64903q;

    public CameraFocusView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f64893d = new Paint();
        this.f64894e = false;
        this.f64895f = false;
        this.f64896g = false;
        this.f64897h = 0L;
        this.f64898i = -12206054;
    }

    @Override // fm0.i
    public void a(float f16, h hVar) {
    }

    @Override // fm0.i
    public void b(float f16, float f17, boolean z16) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            m2.e("MicroMsg.CameraFrontSightView", "LayoutParams is not MarginLayoutParams! use doAimation()", null);
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = ((int) f16) - (this.f64899m / 2);
        marginLayoutParams.topMargin = ((int) f17) - (this.f64900n / 2);
        setLayoutParams(marginLayoutParams);
        setVisibility(0);
        this.f64894e = true;
        this.f64895f = false;
        this.f64896g = false;
        this.f64897h = System.currentTimeMillis();
        invalidate();
    }

    @Override // fm0.i
    public void c(int i16, int i17) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i16;
            layoutParams.height = i17;
        }
        this.f64899m = i16;
        this.f64900n = i17;
        this.f64901o = i16 / 2;
        this.f64902p = i17 / 2;
        this.f64903q = a.b(getContext(), 1);
        Paint paint = this.f64893d;
        paint.setColor(this.f64898i);
        paint.setStrokeWidth(this.f64903q);
        setLayerType(1, null);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.translate(this.f64901o / 2, this.f64902p / 2);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f64897h;
        if (jCurrentTimeMillis > 200) {
            this.f64894e = false;
            this.f64895f = true;
        }
        if (jCurrentTimeMillis > 800) {
            this.f64895f = false;
        }
        if (jCurrentTimeMillis > 1100) {
            this.f64896g = true;
        }
        if (jCurrentTimeMillis > 1300) {
            this.f64896g = false;
            canvas.drawColor(0);
            return;
        }
        boolean z16 = this.f64894e;
        Paint paint = this.f64893d;
        if (z16) {
            float f16 = ((200 - jCurrentTimeMillis) / 200.0f) + 1.0f;
            canvas.scale(f16, f16, this.f64901o / 2, this.f64902p / 2);
            paint.setAlpha((int) ((2.0f - f16) * 255.0f));
        } else {
            canvas.scale(1.0f, 1.0f);
        }
        if (this.f64895f) {
            float f17 = (((jCurrentTimeMillis - 200) % 200) / 200.0f) * 2.0f;
            paint.setAlpha((int) (((f17 > 1.0f ? f17 - 1.0f : 1.0f - f17) * 128.0f) + 127.0f));
        } else {
            paint.setAlpha(255);
        }
        if (this.f64896g) {
            paint.setAlpha((int) ((1.0f - ((jCurrentTimeMillis - 1100) / 200.0f)) * 255.0f));
        }
        canvas.drawLine(0.0f, 0.0f, this.f64901o, 0.0f, paint);
        canvas.drawLine(0.0f, 0.0f, 0.0f, this.f64902p, paint);
        int i16 = this.f64901o;
        canvas.drawLine(i16, 0.0f, i16, this.f64902p, paint);
        int i17 = this.f64902p;
        canvas.drawLine(0.0f, i17, this.f64901o, i17, paint);
        int i18 = this.f64902p;
        canvas.drawLine(0.0f, i18 / 2, this.f64901o / 10, i18 / 2, paint);
        int i19 = this.f64901o;
        int i26 = this.f64902p;
        canvas.drawLine(i19, i26 / 2, (i19 * 9) / 10, i26 / 2, paint);
        int i27 = this.f64901o;
        canvas.drawLine(i27 / 2, 0.0f, i27 / 2, this.f64902p / 10, paint);
        int i28 = this.f64901o;
        canvas.drawLine(i28 / 2, this.f64902p, i28 / 2, (r3 * 9) / 10, paint);
        invalidate();
    }

    @Override // fm0.i
    public void reset() {
    }

    @Override // fm0.i
    public void setFocusColor(int i16) {
        if (i16 != 0) {
            this.f64898i = i16;
            this.f64893d.setColor(i16);
        }
    }

    @Override // fm0.i
    public void setOrientation(int i16) {
    }

    public CameraFocusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64893d = new Paint();
        this.f64894e = false;
        this.f64895f = false;
        this.f64896g = false;
        this.f64897h = 0L;
        this.f64898i = -12206054;
    }

    public CameraFocusView(Context context) {
        super(context);
        this.f64893d = new Paint();
        this.f64894e = false;
        this.f64895f = false;
        this.f64896g = false;
        this.f64897h = 0L;
        this.f64898i = -12206054;
    }
}
