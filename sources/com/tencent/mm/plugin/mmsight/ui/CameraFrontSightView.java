package com.tencent.mm.plugin.mmsight.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes10.dex */
public class CameraFrontSightView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f140315d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f140316e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f140317f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f140318g;

    /* renamed from: h, reason: collision with root package name */
    public long f140319h;

    /* renamed from: i, reason: collision with root package name */
    public int f140320i;

    /* renamed from: m, reason: collision with root package name */
    public int f140321m;

    /* renamed from: n, reason: collision with root package name */
    public int f140322n;

    /* renamed from: o, reason: collision with root package name */
    public int f140323o;

    /* renamed from: p, reason: collision with root package name */
    public int f140324p;

    public CameraFrontSightView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f140315d = new Paint();
        this.f140316e = false;
        this.f140317f = false;
        this.f140318g = false;
        this.f140319h = 0L;
    }

    public void a(float f16, float f17) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CameraFrontSightView", "LayoutParams is not MarginLayoutParams! use doAimation()", null);
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = ((int) f16) - (this.f140320i / 2);
        marginLayoutParams.topMargin = ((int) f17) - (this.f140321m / 2);
        setLayoutParams(marginLayoutParams);
        setVisibility(0);
        this.f140316e = true;
        this.f140317f = false;
        this.f140318g = false;
        this.f140319h = System.currentTimeMillis();
        invalidate();
    }

    public void b(int i16, int i17) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i16;
            layoutParams.height = i17;
        }
        this.f140320i = i16;
        this.f140321m = i17;
        this.f140322n = i16 / 2;
        this.f140323o = i17 / 2;
        this.f140324p = is4.a.b(getContext(), 1);
        Paint paint = this.f140315d;
        paint.setColor(-12206054);
        paint.setStrokeWidth(this.f140324p);
        setLayerType(1, null);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.translate(this.f140322n / 2, this.f140323o / 2);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f140319h;
        if (jCurrentTimeMillis > 200) {
            this.f140316e = false;
            this.f140317f = true;
        }
        if (jCurrentTimeMillis > 800) {
            this.f140317f = false;
        }
        if (jCurrentTimeMillis > 1100) {
            this.f140318g = true;
        }
        if (jCurrentTimeMillis > 1300) {
            this.f140318g = false;
            canvas.drawColor(0);
            return;
        }
        boolean z16 = this.f140316e;
        Paint paint = this.f140315d;
        if (z16) {
            float f16 = ((200 - jCurrentTimeMillis) / 200.0f) + 1.0f;
            canvas.scale(f16, f16, this.f140322n / 2, this.f140323o / 2);
            paint.setAlpha((int) ((2.0f - f16) * 255.0f));
        } else {
            canvas.scale(1.0f, 1.0f);
        }
        if (this.f140317f) {
            float f17 = (((jCurrentTimeMillis - 200) % 200) / 200.0f) * 2.0f;
            paint.setAlpha((int) (((f17 > 1.0f ? f17 - 1.0f : 1.0f - f17) * 128.0f) + 127.0f));
        } else {
            paint.setAlpha(255);
        }
        if (this.f140318g) {
            paint.setAlpha((int) ((1.0f - ((jCurrentTimeMillis - 1100) / 200.0f)) * 255.0f));
        }
        canvas.drawLine(0.0f, 0.0f, this.f140322n, 0.0f, paint);
        canvas.drawLine(0.0f, 0.0f, 0.0f, this.f140323o, paint);
        int i16 = this.f140322n;
        canvas.drawLine(i16, 0.0f, i16, this.f140323o, paint);
        int i17 = this.f140323o;
        canvas.drawLine(0.0f, i17, this.f140322n, i17, paint);
        int i18 = this.f140323o;
        canvas.drawLine(0.0f, i18 / 2, this.f140322n / 10, i18 / 2, paint);
        int i19 = this.f140322n;
        int i26 = this.f140323o;
        canvas.drawLine(i19, i26 / 2, (i19 * 9) / 10, i26 / 2, paint);
        int i27 = this.f140322n;
        canvas.drawLine(i27 / 2, 0.0f, i27 / 2, this.f140323o / 10, paint);
        int i28 = this.f140322n;
        canvas.drawLine(i28 / 2, this.f140323o, i28 / 2, (r3 * 9) / 10, paint);
        invalidate();
    }

    public void setFocusColor(int i16) {
        if (i16 != 0) {
            this.f140315d.setColor(i16);
        }
    }

    public CameraFrontSightView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f140315d = new Paint();
        this.f140316e = false;
        this.f140317f = false;
        this.f140318g = false;
        this.f140319h = 0L;
    }
}
