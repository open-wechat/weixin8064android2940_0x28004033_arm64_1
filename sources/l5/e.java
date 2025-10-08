package l5;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* loaded from: classes12.dex */
public class e extends Drawable implements Animatable {

    /* renamed from: m, reason: collision with root package name */
    public static final Interpolator f295797m = new LinearInterpolator();

    /* renamed from: n, reason: collision with root package name */
    public static final Interpolator f295798n = new r4.b();

    /* renamed from: o, reason: collision with root package name */
    public static final int[] f295799o = {-16777216};

    /* renamed from: d, reason: collision with root package name */
    public final d f295800d;

    /* renamed from: e, reason: collision with root package name */
    public float f295801e;

    /* renamed from: f, reason: collision with root package name */
    public final Resources f295802f;

    /* renamed from: g, reason: collision with root package name */
    public Animator f295803g;

    /* renamed from: h, reason: collision with root package name */
    public float f295804h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f295805i;

    public e(Context context) {
        context.getClass();
        this.f295802f = context.getResources();
        d dVar = new d();
        this.f295800d = dVar;
        dVar.f295784i = f295799o;
        dVar.a(0);
        dVar.f295783h = 2.5f;
        dVar.f295777b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new b(this, dVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f295797m);
        valueAnimatorOfFloat.addListener(new c(this, dVar));
        this.f295803g = valueAnimatorOfFloat;
    }

    public void a(float f16, d dVar, boolean z16) {
        float interpolation;
        float interpolation2;
        if (this.f295805i) {
            d(f16, dVar);
            float fFloor = (float) (Math.floor(dVar.f295788m / 0.8f) + 1.0d);
            float f17 = dVar.f295786k;
            float f18 = dVar.f295787l;
            dVar.f295780e = f17 + (((f18 - 0.01f) - f17) * f16);
            dVar.f295781f = f18;
            float f19 = dVar.f295788m;
            dVar.f295782g = f19 + ((fFloor - f19) * f16);
            return;
        }
        if (f16 != 1.0f || z16) {
            float f26 = dVar.f295788m;
            Interpolator interpolator = f295798n;
            if (f16 < 0.5f) {
                interpolation = dVar.f295786k;
                interpolation2 = (((r4.d) interpolator).getInterpolation(f16 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float f27 = dVar.f295786k + 0.79f;
                interpolation = f27 - (((1.0f - ((r4.d) interpolator).getInterpolation((f16 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = f27;
            }
            float f28 = f26 + (0.20999998f * f16);
            float f29 = (f16 + this.f295804h) * 216.0f;
            dVar.f295780e = interpolation;
            dVar.f295781f = interpolation2;
            dVar.f295782g = f28;
            this.f295801e = f29;
        }
    }

    public final void b(float f16, float f17, float f18, float f19) {
        float f26 = this.f295802f.getDisplayMetrics().density;
        float f27 = f17 * f26;
        d dVar = this.f295800d;
        dVar.f295783h = f27;
        dVar.f295777b.setStrokeWidth(f27);
        dVar.f295792q = f16 * f26;
        dVar.a(0);
        dVar.f295793r = (int) (f18 * f26);
        dVar.f295794s = (int) (f19 * f26);
    }

    public void c(int i16) {
        if (i16 == 0) {
            b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    public void d(float f16, d dVar) {
        if (f16 <= 0.75f) {
            dVar.f295796u = dVar.f295784i[dVar.f295785j];
            return;
        }
        float f17 = (f16 - 0.75f) / 0.25f;
        int[] iArr = dVar.f295784i;
        int i16 = dVar.f295785j;
        int i17 = iArr[i16];
        int i18 = iArr[(i16 + 1) % iArr.length];
        dVar.f295796u = ((((i17 >> 24) & 255) + ((int) ((((i18 >> 24) & 255) - r1) * f17))) << 24) | ((((i17 >> 16) & 255) + ((int) ((((i18 >> 16) & 255) - r3) * f17))) << 16) | ((((i17 >> 8) & 255) + ((int) ((((i18 >> 8) & 255) - r4) * f17))) << 8) | ((i17 & 255) + ((int) (f17 * ((i18 & 255) - r2))));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f295801e, bounds.exactCenterX(), bounds.exactCenterY());
        d dVar = this.f295800d;
        RectF rectF = dVar.f295776a;
        float f16 = dVar.f295792q;
        float fMin = (dVar.f295783h / 2.0f) + f16;
        if (f16 <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((dVar.f295793r * dVar.f295791p) / 2.0f, dVar.f295783h / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f17 = dVar.f295780e;
        float f18 = dVar.f295782g;
        float f19 = (f17 + f18) * 360.0f;
        float f26 = ((dVar.f295781f + f18) * 360.0f) - f19;
        Paint paint = dVar.f295777b;
        paint.setColor(dVar.f295796u);
        paint.setAlpha(dVar.f295795t);
        float f27 = dVar.f295783h / 2.0f;
        rectF.inset(f27, f27);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, dVar.f295779d);
        float f28 = -f27;
        rectF.inset(f28, f28);
        canvas.drawArc(rectF, f19, f26, false, paint);
        if (dVar.f295789n) {
            Path path = dVar.f295790o;
            if (path == null) {
                Path path2 = new Path();
                dVar.f295790o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f29 = (dVar.f295793r * dVar.f295791p) / 2.0f;
            dVar.f295790o.moveTo(0.0f, 0.0f);
            dVar.f295790o.lineTo(dVar.f295793r * dVar.f295791p, 0.0f);
            Path path3 = dVar.f295790o;
            float f36 = dVar.f295793r;
            float f37 = dVar.f295791p;
            path3.lineTo((f36 * f37) / 2.0f, dVar.f295794s * f37);
            dVar.f295790o.offset((fMin2 + rectF.centerX()) - f29, rectF.centerY() + (dVar.f295783h / 2.0f));
            dVar.f295790o.close();
            Paint paint2 = dVar.f295778c;
            paint2.setColor(dVar.f295796u);
            paint2.setAlpha(dVar.f295795t);
            canvas.save();
            canvas.rotate(f19 + f26, rectF.centerX(), rectF.centerY());
            canvas.drawPath(dVar.f295790o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f295800d.f295795t;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f295803g.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        this.f295800d.f295795t = i16;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f295800d.f295777b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f295803g.cancel();
        d dVar = this.f295800d;
        float f16 = dVar.f295780e;
        dVar.f295786k = f16;
        float f17 = dVar.f295781f;
        dVar.f295787l = f17;
        dVar.f295788m = dVar.f295782g;
        if (f17 != f16) {
            this.f295805i = true;
            this.f295803g.setDuration(666L);
            this.f295803g.start();
            return;
        }
        dVar.a(0);
        dVar.f295786k = 0.0f;
        dVar.f295787l = 0.0f;
        dVar.f295788m = 0.0f;
        dVar.f295780e = 0.0f;
        dVar.f295781f = 0.0f;
        dVar.f295782g = 0.0f;
        this.f295803g.setDuration(1332L);
        this.f295803g.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f295803g.cancel();
        this.f295801e = 0.0f;
        d dVar = this.f295800d;
        if (dVar.f295789n) {
            dVar.f295789n = false;
        }
        dVar.a(0);
        dVar.f295786k = 0.0f;
        dVar.f295787l = 0.0f;
        dVar.f295788m = 0.0f;
        dVar.f295780e = 0.0f;
        dVar.f295781f = 0.0f;
        dVar.f295782g = 0.0f;
        invalidateSelf();
    }
}
