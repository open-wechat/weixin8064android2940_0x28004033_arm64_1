package com.tencent.mm.pluginsdk.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.R;
import java.util.Random;

/* loaded from: classes10.dex */
public class k3 extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Context f180453a;

    /* renamed from: b, reason: collision with root package name */
    public final Drawable f180454b;

    /* renamed from: c, reason: collision with root package name */
    public final int f180455c;

    /* renamed from: d, reason: collision with root package name */
    public final int f180456d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f180457e = new Paint(1);

    /* renamed from: f, reason: collision with root package name */
    public final int f180458f;

    /* renamed from: g, reason: collision with root package name */
    public final int f180459g;

    /* renamed from: h, reason: collision with root package name */
    public final int f180460h;

    /* renamed from: i, reason: collision with root package name */
    public final int f180461i;

    /* renamed from: j, reason: collision with root package name */
    public final int f180462j;

    /* renamed from: k, reason: collision with root package name */
    public final int f180463k;

    /* renamed from: l, reason: collision with root package name */
    public final int f180464l;

    /* renamed from: m, reason: collision with root package name */
    public float f180465m;

    /* renamed from: n, reason: collision with root package name */
    public float f180466n;

    /* renamed from: o, reason: collision with root package name */
    public float f180467o;

    /* renamed from: p, reason: collision with root package name */
    public float f180468p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f180469q;

    /* renamed from: r, reason: collision with root package name */
    public int f180470r;

    /* renamed from: s, reason: collision with root package name */
    public int f180471s;

    /* renamed from: t, reason: collision with root package name */
    public final ValueAnimator f180472t;

    /* renamed from: u, reason: collision with root package name */
    public final RectF f180473u;

    public k3(Context context) throws Resources.NotFoundException {
        this.f180454b = null;
        this.f180455c = 0;
        this.f180456d = 0;
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        new AccelerateDecelerateInterpolator();
        new Random(System.currentTimeMillis());
        this.f180464l = 0;
        this.f180465m = -90.0f;
        this.f180466n = 0.0f;
        this.f180467o = 0.0f;
        this.f180468p = 5.0f;
        this.f180469q = false;
        this.f180471s = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
        this.f180472t = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat.addUpdateListener(new j3(this));
        this.f180473u = new RectF();
        this.f180453a = context;
        this.f180455c = is4.a.d(context, R.color.aaq);
        this.f180456d = is4.a.d(context, R.color.a09);
        this.f180454b = context.getResources().getDrawable(js4.d.b() ? R.raw.voiceinput_icon_button_care : R.raw.voiceinput_icon_button);
        is4.a.f(context, R.dimen.adv);
        is4.a.f(context, R.dimen.adu);
        is4.a.f(context, R.dimen.ado);
        this.f180464l = is4.a.f(context, R.dimen.adt);
        this.f180459g = is4.a.d(context, R.color.a__);
        is4.a.f(context, R.dimen.adq);
        this.f180462j = is4.a.f(context, R.dimen.adp);
        this.f180463k = is4.a.d(context, R.color.a_a);
        this.f180470r = is4.a.f(context, R.dimen.ads);
        this.f180460h = is4.a.f(context, R.dimen.ads);
        this.f180461i = is4.a.f(context, R.dimen.adr);
        this.f180458f = is4.a.f(context, R.dimen.adw);
    }

    public final boolean a(Canvas canvas) {
        return canvas == null || canvas.getWidth() == 0 || canvas.getHeight() == 0;
    }

    public void b() {
        this.f180471s = 2;
        this.f180472t.cancel();
        this.f180465m = -90.0f;
        this.f180466n = 0.0f;
        this.f180467o = 0.0f;
        this.f180468p = 5.0f;
        invalidateSelf();
    }

    public void c() {
        this.f180471s = 4;
        ValueAnimator valueAnimator = this.f180472t;
        valueAnimator.cancel();
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator.setDuration(1000L);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i16 = this.f180471s;
        Paint paint = this.f180457e;
        if ((i16 == 6 || i16 == 7) && !a(canvas)) {
            int width = canvas.getWidth() >> 1;
            int height = canvas.getHeight() >> 1;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.f180459g);
            int i17 = this.f180471s;
            int i18 = this.f180460h;
            if (i17 == 7) {
                if (this.f180469q) {
                    this.f180470r -= 4;
                } else {
                    this.f180470r += 4;
                }
                int iMin = Math.min(Math.max(i18, this.f180470r), this.f180461i);
                this.f180470r = iMin;
                canvas.drawCircle(width, height, iMin, paint);
            } else {
                canvas.drawCircle(width, height, i18, paint);
            }
        }
        int i19 = this.f180464l;
        int i26 = this.f180455c;
        Drawable drawable = this.f180454b;
        if (drawable != null && !a(canvas)) {
            if (this.f180471s == 5) {
                drawable.setColorFilter(this.f180456d, PorterDuff.Mode.SRC_ATOP);
            } else {
                drawable.setColorFilter(i26, PorterDuff.Mode.SRC_ATOP);
            }
            int width2 = canvas.getWidth() / 2;
            int height2 = canvas.getHeight() / 2;
            drawable.setBounds(width2 - i19, height2 - i19, width2 + i19, height2 + i19);
            drawable.draw(canvas);
        }
        if (this.f180471s == 4 && canvas != null) {
            paint.setColor(i26);
            paint.setStrokeWidth(this.f180458f);
            paint.setStyle(Paint.Style.STROKE);
            paint.clearShadowLayer();
            paint.setShader(null);
            RectF rectF = this.f180473u;
            int width3 = canvas.getWidth() / 2;
            int i27 = this.f180462j;
            rectF.left = width3 - i27;
            rectF.top = (canvas.getHeight() / 2) - i27;
            rectF.right = (canvas.getWidth() / 2) + i27;
            rectF.bottom = (canvas.getHeight() / 2) + i27;
            canvas.drawArc(rectF, this.f180465m, this.f180467o, false, paint);
            this.f180465m += this.f180466n;
            float f16 = this.f180467o;
            float f17 = this.f180468p;
            float f18 = f16 + f17;
            this.f180467o = f18;
            if (f18 >= 360.0f) {
                this.f180468p = -f17;
                this.f180466n = 5.0f;
            } else if (f18 <= 0.0f) {
                this.f180468p = -f17;
                this.f180466n = 0.0f;
                this.f180465m = -90.0f;
                this.f180467o = 0.0f;
            }
        }
        int i28 = this.f180471s;
        if ((i28 == 6 || i28 == 7) && !a(canvas)) {
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.f180463k);
            canvas.drawCircle(canvas.getWidth() >> 1, canvas.getHeight() >> 1, i19, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f180464l * 2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Context context = this.f180453a;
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
