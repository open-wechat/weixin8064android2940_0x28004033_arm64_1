package xp3;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.view.animation.LinearInterpolator;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class b extends DrawableWrapper {

    /* renamed from: d, reason: collision with root package name */
    public final float f425848d;

    /* renamed from: e, reason: collision with root package name */
    public final float f425849e;

    /* renamed from: f, reason: collision with root package name */
    public final long f425850f;

    /* renamed from: g, reason: collision with root package name */
    public float f425851g;

    /* renamed from: h, reason: collision with root package name */
    public ValueAnimator f425852h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Drawable drawable, float f16, float f17, long j16, int i16, kotlin.jvm.internal.i iVar) {
        super(drawable);
        j16 = (i16 & 8) != 0 ? 1500L : j16;
        o.g(drawable, "drawable");
        this.f425848d = f16;
        this.f425849e = f17;
        this.f425850f = j16;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        o.g(canvas, "canvas");
        if (this.f425852h == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f425848d, this.f425849e);
            valueAnimatorOfFloat.setDuration(this.f425850f);
            valueAnimatorOfFloat.addUpdateListener(new a(this));
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.setRepeatCount(-1);
            this.f425852h = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }
        Drawable drawable = getDrawable();
        o.d(drawable);
        o.f(drawable.getBounds(), "getBounds(...)");
        int iSave = canvas.save();
        canvas.rotate(this.f425851g, (r1.width() * 0.5f) + r1.left, (r1.height() * 0.5f) + r1.top);
        drawable.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z16, boolean z17) {
        if (!z16) {
            ValueAnimator valueAnimator = this.f425852h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.f425852h = null;
        }
        return super.setVisible(z16, z17);
    }
}
