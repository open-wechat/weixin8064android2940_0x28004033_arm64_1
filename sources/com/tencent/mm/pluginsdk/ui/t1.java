package com.tencent.mm.pluginsdk.ui;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;

/* loaded from: classes9.dex */
public abstract class t1 extends BitmapDrawable implements a0 {

    /* renamed from: q */
    public static final com.tencent.mm.sdk.platformtools.r3 f180879q = com.tencent.mm.sdk.platformtools.f4.f182064b.f182065a;

    /* renamed from: d */
    public final Paint f180880d;

    /* renamed from: e */
    public final boolean f180881e;

    /* renamed from: f */
    public boolean f180882f;

    /* renamed from: g */
    public boolean f180883g;

    /* renamed from: h */
    public boolean f180884h;

    /* renamed from: i */
    public final p1 f180885i;

    /* renamed from: m */
    public String f180886m;

    /* renamed from: n */
    public final float f180887n;

    /* renamed from: o */
    public r1 f180888o;

    /* renamed from: p */
    public final Runnable f180889p;

    public t1(p1 p1Var, String str) {
        super(p1Var.A6());
        Paint paint = new Paint();
        this.f180880d = paint;
        this.f180881e = false;
        this.f180882f = false;
        this.f180887n = 1.0f;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setFlags(1);
        paint2.setAntiAlias(true);
        this.f180889p = new o1(this);
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        this.f180885i = p1Var;
        this.f180886m = str;
        p1Var.Q4(this);
    }

    public void U(String str) {
        r1 r1Var = this.f180888o;
        if ((r1Var == null || !r1Var.U(str)) && str != null && str.equals(this.f180886m)) {
            f180879q.e(this.f180889p, 0L);
        }
    }

    public void a(String str) {
        if (str == null || str.length() <= 0 || str.equals(this.f180886m)) {
            return;
        }
        this.f180886m = str;
        f180879q.d(this.f180889p);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect;
        boolean z16 = this.f180882f;
        p1 p1Var = this.f180885i;
        Bitmap bitmapE9 = z16 ? p1Var.e9(this.f180886m, canvas.getWidth(), canvas.getHeight(), 1) : this.f180883g ? p1Var.e0(this.f180886m) : p1Var.loadBitmap(this.f180886m);
        if (bitmapE9 == null || bitmapE9.isRecycled()) {
            bitmapE9 = p1Var.A6();
            if (this.f180883g) {
                this.f180884h = true;
            } else {
                this.f180884h = false;
            }
        } else {
            this.f180884h = false;
        }
        Rect bounds = getBounds();
        if (this.f180887n > 1.0f || this.f180881e) {
            int height = (bitmapE9.getHeight() / 15) / 2;
            int width = (bitmapE9.getWidth() / 15) / 2;
            rect = new Rect(width, height, bitmapE9.getWidth() - width, bitmapE9.getHeight() - height);
        } else {
            rect = null;
        }
        canvas.drawBitmap(bitmapE9, rect, bounds, this.f180880d);
    }

    @Override // com.tencent.mm.pluginsdk.ui.a0
    public void onScrollStateChanged(boolean z16) {
        if (z16) {
            this.f180883g = true;
            return;
        }
        if (this.f180883g) {
            this.f180883g = false;
            if (this.f180884h) {
                this.f180884h = false;
                invalidateSelf();
            }
        }
    }

    public t1(p1 p1Var, String str, boolean z16) {
        super(p1Var.A6());
        Paint paint = new Paint();
        this.f180880d = paint;
        this.f180881e = false;
        this.f180882f = false;
        this.f180887n = 1.0f;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setFlags(1);
        paint2.setAntiAlias(true);
        this.f180889p = new o1(this);
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        this.f180881e = z16;
        this.f180885i = p1Var;
        this.f180886m = str;
        p1Var.Q4(this);
    }
}
