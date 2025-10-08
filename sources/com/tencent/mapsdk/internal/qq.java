package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* loaded from: classes3.dex */
public final class qq extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    private Path f32453a;

    /* renamed from: b, reason: collision with root package name */
    private Paint f32454b;

    /* renamed from: c, reason: collision with root package name */
    private Paint f32455c;

    /* renamed from: d, reason: collision with root package name */
    private RectF f32456d;

    /* renamed from: e, reason: collision with root package name */
    private float f32457e;

    /* renamed from: f, reason: collision with root package name */
    private float f32458f;

    /* renamed from: g, reason: collision with root package name */
    private int f32459g;

    public qq(Context context) {
        super(context);
        this.f32459g = -1;
        a();
    }

    private void a() {
        this.f32458f = getResources().getDisplayMetrics().density / 2.0f;
        this.f32453a = new Path();
        b();
    }

    private void b() {
        Paint paint = new Paint();
        this.f32454b = paint;
        paint.setColor(this.f32459g);
        this.f32454b.setAntiAlias(true);
        this.f32454b.setStyle(Paint.Style.FILL);
        this.f32454b.setShadowLayer(this.f32458f, 0.0f, 0.0f, -1);
        Paint paint2 = new Paint();
        this.f32455c = paint2;
        paint2.setColor(this.f32459g);
        this.f32455c.setAntiAlias(true);
        this.f32455c.setStyle(Paint.Style.STROKE);
        this.f32455c.setShadowLayer(this.f32458f, 0.0f, 0.0f, -16777216);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int iSaveLayer = canvas.saveLayer(this.f32456d, null, 31);
        canvas.drawColor(this.f32459g);
        canvas.drawPath(this.f32453a, this.f32455c);
        if (Build.VERSION.SDK_INT <= 27) {
            this.f32454b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawPath(this.f32453a, this.f32454b);
        } else {
            this.f32454b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            Path path = new Path();
            path.addRect(0.0f, 0.0f, getWidth(), getHeight(), Path.Direction.CW);
            path.op(this.f32453a, Path.Op.DIFFERENCE);
            canvas.drawPath(path, this.f32454b);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (this.f32456d == null) {
            this.f32456d = new RectF();
        }
        this.f32456d.right = getMeasuredWidth();
        this.f32456d.bottom = getMeasuredHeight();
        if (this.f32456d.width() < this.f32456d.height()) {
            this.f32457e = this.f32456d.width() / 2.0f;
        } else {
            this.f32457e = this.f32456d.height() / 2.0f;
        }
        this.f32453a.reset();
        Path path = this.f32453a;
        RectF rectF = this.f32456d;
        float f16 = this.f32457e;
        path.addRoundRect(rectF, f16, f16, Path.Direction.CW);
    }

    public final void setDarkStyle(boolean z16) {
        if (z16) {
            this.f32459g = Color.parseColor("#2C2C2C");
        } else {
            this.f32459g = -1;
        }
        b();
        invalidate();
    }

    private qq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32459g = -1;
        a();
    }

    private void a(Canvas canvas) {
        if (Build.VERSION.SDK_INT <= 27) {
            this.f32454b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawPath(this.f32453a, this.f32454b);
            return;
        }
        this.f32454b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        Path path = new Path();
        path.addRect(0.0f, 0.0f, getWidth(), getHeight(), Path.Direction.CW);
        path.op(this.f32453a, Path.Op.DIFFERENCE);
        canvas.drawPath(path, this.f32454b);
    }
}
