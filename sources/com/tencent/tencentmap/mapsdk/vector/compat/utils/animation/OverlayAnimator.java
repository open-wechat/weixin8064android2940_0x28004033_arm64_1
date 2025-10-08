package com.tencent.tencentmap.mapsdk.vector.compat.utils.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* loaded from: classes11.dex */
public abstract class OverlayAnimator {

    /* renamed from: a, reason: collision with root package name */
    public Object f202036a;

    /* renamed from: b, reason: collision with root package name */
    public long f202037b;

    /* renamed from: c, reason: collision with root package name */
    public AnimatorSet f202038c = new AnimatorSet();

    public OverlayAnimator(Object obj, long j16) {
        this.f202036a = obj;
        this.f202037b = Math.max(0L, j16);
    }

    public void addAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.f202038c.addListener(animatorListener);
    }

    public void cancelAnimation() {
        synchronized (this) {
            this.f202038c.cancel();
        }
    }

    public abstract ValueAnimator createSegmentAnimator(int i16);

    public void endAnimation() {
        synchronized (this) {
            this.f202038c.end();
        }
    }

    public AnimatorSet getAnimatorSet() {
        return this.f202038c;
    }

    public long getDuration() {
        return this.f202037b;
    }

    public Object getObject() {
        return this.f202036a;
    }

    public void setAnimatorSet(AnimatorSet animatorSet) {
        this.f202038c = animatorSet;
    }

    public void setDuration(long j16) {
        this.f202037b = j16;
    }

    public void setObject(Object obj) {
        this.f202036a = obj;
    }

    public void startAnimation() {
        synchronized (this) {
            if (!this.f202038c.isRunning()) {
                this.f202038c.start();
            }
        }
    }
}
