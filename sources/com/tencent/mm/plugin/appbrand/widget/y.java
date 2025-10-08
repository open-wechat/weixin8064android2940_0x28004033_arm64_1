package com.tencent.mm.plugin.appbrand.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes12.dex */
public class y extends Drawable {

    /* renamed from: n, reason: collision with root package name */
    public static final RectF f86848n = new RectF(-21.0f, -21.0f, 21.0f, 21.0f);

    /* renamed from: o, reason: collision with root package name */
    public static final RectF f86849o = new RectF(-19.0f, -19.0f, 19.0f, 19.0f);

    /* renamed from: d, reason: collision with root package name */
    public Paint f86850d;

    /* renamed from: f, reason: collision with root package name */
    public final int f86852f;

    /* renamed from: g, reason: collision with root package name */
    public final int f86853g = 4;

    /* renamed from: h, reason: collision with root package name */
    public int f86854h = -16777216;

    /* renamed from: i, reason: collision with root package name */
    public final CircleProgressDrawable$RingPathTransform f86855i = new CircleProgressDrawable$RingPathTransform(null);

    /* renamed from: m, reason: collision with root package name */
    public final CircleProgressDrawable$RingRotation f86856m = new CircleProgressDrawable$RingRotation(null);

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f86851e = new ArrayList();

    public y(Context context) {
        this.f86852f = Math.round(context.getResources().getDisplayMetrics().density * 48.0f);
    }

    public final boolean a() {
        Iterator it = this.f86851e.iterator();
        while (it.hasNext()) {
            if (((Animator) it.next()).isStarted()) {
                return true;
            }
        }
        return false;
    }

    public void b() {
        stop();
        ArrayList arrayList = this.f86851e;
        arrayList.clear();
        CircleProgressDrawable$RingPathTransform circleProgressDrawable$RingPathTransform = this.f86855i;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(circleProgressDrawable$RingPathTransform, "trimPathStart", 0.0f, 0.75f);
        objectAnimatorOfFloat.setDuration(1333L);
        objectAnimatorOfFloat.setInterpolator(x.f86847a);
        objectAnimatorOfFloat.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(circleProgressDrawable$RingPathTransform, "trimPathEnd", 0.0f, 0.75f);
        objectAnimatorOfFloat2.setDuration(1333L);
        objectAnimatorOfFloat2.setInterpolator(w.f86846a);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(circleProgressDrawable$RingPathTransform, "trimPathOffset", 0.0f, 0.25f);
        objectAnimatorOfFloat3.setDuration(1333L);
        Interpolator interpolator = v.f86845a;
        objectAnimatorOfFloat3.setInterpolator(interpolator);
        objectAnimatorOfFloat3.setRepeatCount(-1);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        arrayList.add(animatorSet);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f86856m, "rotation", 0.0f, 720.0f);
        objectAnimatorOfFloat4.setDuration(6665L);
        objectAnimatorOfFloat4.setInterpolator(interpolator);
        objectAnimatorOfFloat4.setRepeatCount(-1);
        arrayList.add(objectAnimatorOfFloat4);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.width() == 0 || bounds.height() == 0) {
            return;
        }
        if (this.f86850d == null) {
            Paint paint = new Paint();
            this.f86850d = paint;
            paint.setAntiAlias(true);
            this.f86850d.setStyle(Paint.Style.STROKE);
            this.f86850d.setStrokeWidth(this.f86853g);
            this.f86850d.setStrokeCap(Paint.Cap.SQUARE);
            this.f86850d.setStrokeJoin(Paint.Join.MITER);
        }
        int iSave = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        Paint paint2 = this.f86850d;
        RectF rectF = f86848n;
        canvas.scale(iWidth / rectF.width(), iHeight / rectF.height());
        canvas.translate(rectF.width() / 2.0f, rectF.height() / 2.0f);
        int iSave2 = canvas.save();
        paint2.setColor(this.f86854h);
        canvas.rotate(this.f86856m.f85757a);
        CircleProgressDrawable$RingPathTransform circleProgressDrawable$RingPathTransform = this.f86855i;
        float f16 = circleProgressDrawable$RingPathTransform.f85756c;
        float f17 = circleProgressDrawable$RingPathTransform.f85754a;
        canvas.drawArc(f86849o, (-90.0f) + ((f16 + f17) * 360.0f), (circleProgressDrawable$RingPathTransform.f85755b - f17) * 360.0f, false, paint2);
        canvas.restoreToCount(iSave2);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f86852f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f86852f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean isRunning() {
        return a();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public void start() {
        if (a()) {
            return;
        }
        Iterator it = this.f86851e.iterator();
        while (it.hasNext()) {
            ((Animator) it.next()).start();
        }
        invalidateSelf();
    }

    public void stop() {
        Iterator it = this.f86851e.iterator();
        while (it.hasNext()) {
            ((Animator) it.next()).end();
        }
    }
}
