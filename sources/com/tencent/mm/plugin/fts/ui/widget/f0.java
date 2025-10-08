package com.tencent.mm.plugin.fts.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class f0 extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Context f129914a;

    /* renamed from: b, reason: collision with root package name */
    public Drawable f129915b;

    /* renamed from: c, reason: collision with root package name */
    public final Drawable f129916c;

    /* renamed from: d, reason: collision with root package name */
    public final int f129917d;

    /* renamed from: e, reason: collision with root package name */
    public int f129918e;

    /* renamed from: g, reason: collision with root package name */
    public final int f129920g;

    /* renamed from: h, reason: collision with root package name */
    public final int f129921h;

    /* renamed from: i, reason: collision with root package name */
    public final int f129922i;

    /* renamed from: j, reason: collision with root package name */
    public final int f129923j;

    /* renamed from: k, reason: collision with root package name */
    public final int f129924k;

    /* renamed from: m, reason: collision with root package name */
    public int f129926m;

    /* renamed from: p, reason: collision with root package name */
    public final int f129929p;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f129919f = new Paint(1);

    /* renamed from: l, reason: collision with root package name */
    public boolean f129925l = false;

    /* renamed from: n, reason: collision with root package name */
    public int f129927n = 2;

    /* renamed from: o, reason: collision with root package name */
    public int f129928o = 0;

    public f0(Context context) {
        this.f129917d = 0;
        this.f129918e = 0;
        this.f129924k = 0;
        this.f129929p = 0;
        this.f129914a = context;
        this.f129917d = is4.a.d(context, R.color.aaq);
        this.f129918e = is4.a.d(context, R.color.aaw);
        this.f129915b = context.getResources().getDrawable(R.drawable.c67);
        this.f129916c = context.getResources().getDrawable(R.drawable.c68);
        this.f129924k = is4.a.b(context, 24);
        this.f129920g = is4.a.d(context, R.color.a__);
        this.f129923j = is4.a.d(context, R.color.a_a);
        this.f129926m = is4.a.b(context, 47);
        this.f129921h = is4.a.b(context, 47);
        this.f129922i = is4.a.b(context, 60);
        this.f129929p = 4;
    }

    public final boolean a(Canvas canvas) {
        return canvas == null || canvas.getWidth() == 0 || canvas.getHeight() == 0;
    }

    public final void b(Canvas canvas, boolean z16) {
        Drawable drawable;
        int i16;
        if (this.f129915b == null || a(canvas)) {
            return;
        }
        if (z16) {
            drawable = this.f129916c;
            i16 = this.f129917d;
        } else {
            drawable = this.f129915b;
            i16 = this.f129918e;
        }
        int width = canvas.getWidth() / 2;
        int height = canvas.getHeight() / 2;
        int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
        int intrinsicHeight = drawable.getIntrinsicHeight() / 2;
        Paint paint = this.f129919f;
        paint.setShader(null);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i16);
        canvas.drawCircle(width, height, this.f129924k, paint);
        drawable.setBounds(width - intrinsicWidth, height - intrinsicHeight, width + intrinsicWidth, height + intrinsicHeight);
        drawable.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i16 = this.f129927n;
        Paint paint = this.f129919f;
        if ((i16 == 6 || i16 == 7) && !a(canvas)) {
            int width = canvas.getWidth() >> 1;
            int height = canvas.getHeight() >> 1;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.f129920g);
            int i17 = this.f129927n;
            int i18 = this.f129921h;
            if (i17 == 7) {
                boolean z16 = this.f129925l;
                int i19 = this.f129929p;
                if (z16) {
                    this.f129926m -= i19;
                } else {
                    this.f129926m += i19;
                }
                int iMin = Math.min(Math.max(i18, this.f129926m), this.f129922i);
                this.f129926m = iMin;
                canvas.drawCircle(width, height, iMin, paint);
            } else {
                canvas.drawCircle(width, height, i18, paint);
            }
        }
        int i26 = this.f129927n;
        if (i26 == 6 || i26 == 7) {
            b(canvas, true);
        } else {
            b(canvas, false);
        }
        int i27 = this.f129927n;
        if ((i27 == 6 || i27 == 7) && !a(canvas)) {
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.f129923j);
            canvas.drawCircle(canvas.getWidth() >> 1, canvas.getHeight() >> 1, this.f129924k, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f129924k * 2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Context context = this.f129914a;
        if (context == null) {
            return 0;
        }
        return is4.a.B(context);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
