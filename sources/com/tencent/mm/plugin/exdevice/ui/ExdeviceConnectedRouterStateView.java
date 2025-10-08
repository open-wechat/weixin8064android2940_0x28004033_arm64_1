package com.tencent.mm.plugin.exdevice.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public class ExdeviceConnectedRouterStateView extends ImageView {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f93700d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f93701e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f93702f;

    /* renamed from: g, reason: collision with root package name */
    public int f93703g;

    /* renamed from: h, reason: collision with root package name */
    public final int f93704h;

    /* renamed from: i, reason: collision with root package name */
    public final int f93705i;

    /* renamed from: m, reason: collision with root package name */
    public int f93706m;

    /* renamed from: n, reason: collision with root package name */
    public int f93707n;

    /* renamed from: o, reason: collision with root package name */
    public final int f93708o;

    /* renamed from: p, reason: collision with root package name */
    public int f93709p;

    /* renamed from: q, reason: collision with root package name */
    public final Runnable f93710q;

    public ExdeviceConnectedRouterStateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f93709p == 1) {
            int width = getWidth() / 2;
            Paint paint = this.f93702f;
            paint.setARGB(255, 103, 209, 79);
            paint.setStrokeWidth(this.f93708o);
            int i16 = this.f93706m;
            int i17 = this.f93704h;
            if (i16 == -1) {
                this.f93706m = (width * 2) - i17;
            }
            if (this.f93707n == -1) {
                this.f93707n = this.f93706m;
            }
            canvas.drawArc(new RectF(i17, this.f93705i, this.f93706m, this.f93707n), 270.0f, this.f93703g, false, paint);
            int i18 = this.f93703g + 5;
            this.f93703g = i18;
            if (i18 > 365) {
                this.f93703g = 0;
            }
            com.tencent.mm.sdk.platformtools.q3 q3Var = this.f93700d;
            Runnable runnable = this.f93710q;
            q3Var.removeCallbacks(runnable);
            q3Var.postDelayed(runnable, 100);
        }
    }

    public void setState(int i16) {
        this.f93709p = i16;
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f93700d;
        Runnable runnable = this.f93710q;
        q3Var.removeCallbacks(runnable);
        q3Var.postDelayed(runnable, 10);
    }

    public ExdeviceConnectedRouterStateView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f93703g = 2;
        this.f93704h = -1;
        this.f93705i = -1;
        this.f93706m = -1;
        this.f93707n = -1;
        this.f93708o = -1;
        this.f93710q = new x1(this);
        this.f93701e = context;
        Paint paint = new Paint();
        this.f93702f = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        int iB = is4.a.b(context, 2);
        this.f93704h = iB;
        this.f93705i = iB;
        this.f93708o = is4.a.b(context, 3);
        this.f93700d = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
    }
}
