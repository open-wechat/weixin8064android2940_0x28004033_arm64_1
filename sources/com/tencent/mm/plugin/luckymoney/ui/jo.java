package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class jo extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Context f138450a;

    /* renamed from: b, reason: collision with root package name */
    public final Drawable f138451b;

    /* renamed from: c, reason: collision with root package name */
    public final Drawable f138452c;

    /* renamed from: e, reason: collision with root package name */
    public final int f138454e;

    /* renamed from: f, reason: collision with root package name */
    public final int f138455f;

    /* renamed from: g, reason: collision with root package name */
    public final int f138456g;

    /* renamed from: h, reason: collision with root package name */
    public final int f138457h;

    /* renamed from: i, reason: collision with root package name */
    public final int f138458i;

    /* renamed from: k, reason: collision with root package name */
    public int f138460k;

    /* renamed from: l, reason: collision with root package name */
    public int f138461l;

    /* renamed from: d, reason: collision with root package name */
    public final Paint f138453d = new Paint(1);

    /* renamed from: j, reason: collision with root package name */
    public boolean f138459j = false;

    /* renamed from: m, reason: collision with root package name */
    public int f138462m = 2;

    /* renamed from: n, reason: collision with root package name */
    public final int f138463n = 2;

    public jo(Context context) {
        this.f138450a = context;
        is4.a.d(context, R.color.f36201xo);
        is4.a.d(context, R.color.a09);
        this.f138451b = context.getResources().getDrawable(R.drawable.c_s);
        this.f138452c = context.getResources().getDrawable(R.drawable.c_s);
        this.f138457h = is4.a.b(context, 24);
        this.f138458i = is4.a.b(context, 34);
        this.f138454e = is4.a.d(context, R.color.f36199xn);
        this.f138461l = is4.a.a(context, 40.0f);
        this.f138455f = is4.a.a(context, 40.0f);
        this.f138456g = is4.a.a(context, 56.0f);
    }

    public final void a(Canvas canvas, boolean z16) {
        int i16;
        Drawable drawable = this.f138451b;
        if (drawable != null) {
            if (canvas == null || canvas.getWidth() == 0 || canvas.getHeight() == 0) {
                return;
            }
            if (z16) {
                drawable = this.f138452c;
                i16 = this.f138458i;
            } else {
                i16 = this.f138457h;
            }
            int width = canvas.getWidth() / 2;
            int height = canvas.getHeight() / 2;
            drawable.setBounds(width - i16, height - i16, width + i16, height + i16);
            drawable.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i16 = this.f138462m;
        if (i16 == 6 || i16 == 7) {
            if (!(canvas == null || canvas.getWidth() == 0 || canvas.getHeight() == 0)) {
                int width = canvas.getWidth() >> 1;
                int height = canvas.getHeight() >> 1;
                Paint paint = this.f138453d;
                paint.setShader(null);
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(this.f138454e);
                int i17 = this.f138462m;
                int i18 = this.f138455f;
                if (i17 == 7) {
                    boolean z16 = this.f138459j;
                    int i19 = this.f138463n;
                    if (z16) {
                        this.f138461l -= i19;
                    } else {
                        this.f138461l += i19;
                    }
                    int iMin = Math.min(Math.max(i18, this.f138461l), this.f138456g);
                    this.f138461l = iMin;
                    canvas.drawCircle(width, height, iMin, paint);
                } else {
                    canvas.drawCircle(width, height, i18, paint);
                }
            }
        }
        int i26 = this.f138462m;
        if (i26 == 6 || i26 == 7) {
            a(canvas, true);
        } else {
            a(canvas, false);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f138457h * 2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Context context = this.f138450a;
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
