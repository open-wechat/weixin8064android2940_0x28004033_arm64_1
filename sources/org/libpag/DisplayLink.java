package org.libpag;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;

/* loaded from: classes14.dex */
class DisplayLink implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    private ValueAnimator f321566a;
    private long nativeContext = 0;

    /* renamed from: b, reason: collision with root package name */
    private Handler f321567b = new Handler(Looper.getMainLooper());

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DisplayLink.this.f321566a.start();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DisplayLink.this.f321566a.cancel();
        }
    }

    private DisplayLink() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f321566a = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1000L);
        this.f321566a.addUpdateListener(this);
        this.f321566a.setRepeatCount(-1);
    }

    public static DisplayLink Create(long j16) {
        DisplayLink displayLink = new DisplayLink();
        displayLink.nativeContext = j16;
        return displayLink;
    }

    private native void onUpdate(long j16);

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        onUpdate(this.nativeContext);
    }

    public void start() {
        this.f321567b.post(new a());
    }

    public void stop() {
        this.f321567b.post(new b());
    }
}
