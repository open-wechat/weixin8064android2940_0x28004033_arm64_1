package vq0;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SizeF;
import android.view.animation.LinearInterpolator;

/* loaded from: classes6.dex */
public class g extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Context f385403a;

    /* renamed from: c, reason: collision with root package name */
    public final i f385405c;

    /* renamed from: e, reason: collision with root package name */
    public final ValueAnimator f385407e;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f385404b = new Paint(1);

    /* renamed from: d, reason: collision with root package name */
    public f f385406d = f.IDLE;

    public g(Context context, h hVar) {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-1.0f, 1.0f);
        this.f385407e = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat.addUpdateListener(new e(this));
        this.f385403a = context;
        this.f385405c = new i(context, hVar);
    }

    public final boolean a(Canvas canvas) {
        return canvas == null || canvas.getWidth() == 0 || canvas.getHeight() == 0;
    }

    public final void b(Canvas canvas, int i16, SizeF sizeF) {
        Paint paint = this.f385404b;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i16);
        int width = canvas.getWidth() >> 1;
        int height = canvas.getHeight() >> 1;
        float width2 = sizeF.getWidth() / 2.0f;
        float height2 = sizeF.getHeight() / 2.0f;
        i iVar = this.f385405c;
        float f16 = width;
        float f17 = height;
        iVar.f385423m.set(f16 - width2, f17 - height2, f16 + width2, f17 + height2);
        canvas.drawOval(iVar.f385423m, paint);
    }

    public final void c(Canvas canvas, Drawable drawable, SizeF sizeF) {
        int width = canvas.getWidth() >> 1;
        int height = canvas.getHeight() >> 1;
        int width2 = (int) (sizeF.getWidth() / 2.0f);
        int height2 = (int) (sizeF.getHeight() / 2.0f);
        drawable.setBounds(width - width2, height - height2, width + width2, height + height2);
        drawable.draw(canvas);
    }

    public void d() {
        f fVar = this.f385406d;
        f fVar2 = f.IDLE;
        if (fVar == fVar2) {
            return;
        }
        this.f385406d = fVar2;
        this.f385407e.cancel();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iOrdinal = this.f385406d.ordinal();
        i iVar = this.f385405c;
        if (iOrdinal == 0) {
            if (iVar.f385411a == null || a(canvas)) {
                return;
            }
            b(canvas, iVar.f385413c, iVar.f385421k);
            c(canvas, iVar.f385411a, iVar.f385418h);
            return;
        }
        Paint paint = this.f385404b;
        if (iOrdinal == 1) {
            if (!a(canvas)) {
                int width = canvas.getWidth() >> 1;
                int height = canvas.getHeight() >> 1;
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(iVar.f385417g);
                canvas.drawCircle(width, height, iVar.f385426p / 2.0f, paint);
            }
            if (iVar.f385412b == null || a(canvas)) {
                return;
            }
            b(canvas, iVar.f385414d, iVar.f385422l);
            c(canvas, iVar.f385412b, iVar.f385419i);
            return;
        }
        if (iOrdinal == 2) {
            if (iVar.f385412b == null || a(canvas)) {
                return;
            }
            b(canvas, iVar.f385416f, iVar.f385421k);
            c(canvas, iVar.f385412b, iVar.f385420j);
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        if (iVar.f385411a != null && !a(canvas)) {
            b(canvas, iVar.f385413c, iVar.f385421k);
            c(canvas, iVar.f385411a, iVar.f385418h);
        }
        paint.setColor(iVar.f385415e);
        canvas.drawOval(iVar.f385423m, paint);
    }

    public void e() {
        f fVar = this.f385406d;
        f fVar2 = f.PRESS;
        if (fVar == fVar2) {
            return;
        }
        this.f385406d = fVar2;
        ValueAnimator valueAnimator = this.f385407e;
        if (!valueAnimator.isStarted()) {
            valueAnimator.start();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Context context = this.f385403a;
        if (context == null) {
            return 0;
        }
        return is4.a.k(context);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Context context = this.f385403a;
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
