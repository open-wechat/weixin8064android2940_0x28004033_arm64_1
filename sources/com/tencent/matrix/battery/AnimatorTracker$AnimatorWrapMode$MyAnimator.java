package com.tencent.matrix.battery;

import android.animation.AnimationHandler;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa.b;
import rg.g;
import rg.i;
import rg.j;
import rg.k;
import rg.k1;
import zn.a;

@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0001=B\u001b\b\u0002\u0012\u0006\u00102\u001a\u00020\u0001\u0012\b\u00106\u001a\u0004\u0018\u00010-\u00a2\u0006\u0004\b:\u0010;J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u0012\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0001H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0006H\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0017J\b\u0010\u0018\u001a\u00020\u000bH\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0016J\u0012\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010\u001d\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001eH\u0016J\u0012\u0010!\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010 H\u0016J\u0012\u0010\"\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010 H\u0016J\b\u0010#\u001a\u00020\u0006H\u0016J\b\u0010$\u001a\u00020\u0006H\u0016J\b\u0010%\u001a\u00020\u0006H\u0016J\u0012\u0010(\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010&H\u0016J\u0013\u0010*\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010&H\u0096\u0002J\b\u0010,\u001a\u00020+H\u0016J\b\u0010.\u001a\u00020-H\u0016J\u0010\u00100\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u0003H\u0016J\u0010\u00101\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0003H\u0016R\u0017\u00102\u001a\u00020\u00018\u0006\u00a2\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u00106\u001a\u0004\u0018\u00010-8\u0006\u00a2\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109\u00a8\u0006>"}, d2 = {"com/tencent/matrix/battery/AnimatorTracker$AnimatorWrapMode$MyAnimator", "Landroid/animation/Animator;", "Landroid/animation/AnimationHandler$AnimationFrameCallback;", "", "getStartDelay", "startDelay", "Loh5/f0;", "setStartDelay", "duration", "setDuration", "getDuration", "Landroid/animation/TimeInterpolator;", "value", "setInterpolator", "", "isRunning", "clone", "start", "cancel", "end", "pause", "resume", "isPaused", "getTotalDuration", "getInterpolator", "isStarted", "Landroid/animation/Animator$AnimatorListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addListener", "removeListener", "Ljava/util/ArrayList;", "getListeners", "Landroid/animation/Animator$AnimatorPauseListener;", "addPauseListener", "removePauseListener", "removeAllListeners", "setupStartValues", "setupEndValues", "", "target", "setTarget", "other", "equals", "", "hashCode", "", "toString", "frameTime", "doAnimationFrame", "commitAnimationFrame", b.ORIGIN, "Landroid/animation/Animator;", "getOrigin", "()Landroid/animation/Animator;", "taskName", "Ljava/lang/String;", "getTaskName", "()Ljava/lang/String;", "<init>", "(Landroid/animation/Animator;Ljava/lang/String;)V", "Companion", "rg/i", "plugin-report_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AnimatorTracker$AnimatorWrapMode$MyAnimator extends Animator implements AnimationHandler.AnimationFrameCallback {
    public static final i Companion = new i(null);
    private final Animator origin;
    private final String taskName;

    public /* synthetic */ AnimatorTracker$AnimatorWrapMode$MyAnimator(Animator animator, String str, kotlin.jvm.internal.i iVar) {
        this(animator, str);
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener animatorListener) {
        this.origin.addListener(animatorListener);
    }

    @Override // android.animation.Animator
    public void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.origin.addPauseListener(animatorPauseListener);
    }

    @Override // android.animation.Animator
    public void cancel() {
        this.origin.cancel();
    }

    public void commitAnimationFrame(long j16) throws Exception {
        try {
            g.f345283f.h(this.taskName, this.origin.hashCode(), new j(this, j16));
        } catch (Exception e16) {
            m2.n("Matrix.battery.AnimatorTracker", e16, "wrapAnimatorErr: " + e16.getMessage(), new Object[0]);
            boolean z16 = k1.f345319n;
            if (k1.f345319n) {
                a.a(1, "errTrackAnimator", e16, null, "AnimatorWrap", "commitAnimationFrame");
            }
            throw e16;
        }
    }

    public boolean doAnimationFrame(long frameTime) throws Exception {
        try {
            return ((Boolean) g.f345283f.h(this.taskName, this.origin.hashCode(), new k(this, frameTime))).booleanValue();
        } catch (Exception e16) {
            m2.n("Matrix.battery.AnimatorTracker", e16, "wrapAnimatorErr: " + e16.getMessage(), new Object[0]);
            boolean z16 = k1.f345319n;
            if (k1.f345319n) {
                a.a(1, "errTrackAnimator", e16, null, "AnimatorWrap", "doAnimationFrame");
            }
            throw e16;
        }
    }

    @Override // android.animation.Animator
    public void end() {
        this.origin.end();
    }

    public boolean equals(Object other) {
        return o.b(this.origin, other);
    }

    @Override // android.animation.Animator
    public long getDuration() {
        return this.origin.getDuration();
    }

    @Override // android.animation.Animator
    public TimeInterpolator getInterpolator() {
        TimeInterpolator interpolator = this.origin.getInterpolator();
        o.f(interpolator, "getInterpolator(...)");
        return interpolator;
    }

    @Override // android.animation.Animator
    public ArrayList<Animator.AnimatorListener> getListeners() {
        ArrayList<Animator.AnimatorListener> listeners = this.origin.getListeners();
        o.f(listeners, "getListeners(...)");
        return listeners;
    }

    public final Animator getOrigin() {
        return this.origin;
    }

    @Override // android.animation.Animator
    public long getStartDelay() {
        return this.origin.getStartDelay();
    }

    public final String getTaskName() {
        return this.taskName;
    }

    @Override // android.animation.Animator
    public long getTotalDuration() {
        return this.origin.getTotalDuration();
    }

    public int hashCode() {
        return this.origin.hashCode();
    }

    @Override // android.animation.Animator
    public boolean isPaused() {
        return this.origin.isPaused();
    }

    @Override // android.animation.Animator
    public boolean isRunning() {
        return this.origin.isRunning();
    }

    @Override // android.animation.Animator
    public boolean isStarted() {
        return this.origin.isStarted();
    }

    @Override // android.animation.Animator
    public void pause() {
        this.origin.pause();
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        this.origin.removeAllListeners();
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener animatorListener) {
        this.origin.removeListener(animatorListener);
    }

    @Override // android.animation.Animator
    public void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.origin.removePauseListener(animatorPauseListener);
    }

    @Override // android.animation.Animator
    public void resume() {
        this.origin.resume();
    }

    @Override // android.animation.Animator
    public Animator setDuration(long duration) {
        Animator duration2 = this.origin.setDuration(duration);
        o.f(duration2, "setDuration(...)");
        return duration2;
    }

    @Override // android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
        this.origin.setInterpolator(timeInterpolator);
    }

    @Override // android.animation.Animator
    public void setStartDelay(long j16) {
        this.origin.setStartDelay(j16);
    }

    @Override // android.animation.Animator
    public void setTarget(Object obj) {
        this.origin.setTarget(obj);
    }

    @Override // android.animation.Animator
    public void setupEndValues() {
        this.origin.setupEndValues();
    }

    @Override // android.animation.Animator
    public void setupStartValues() {
        this.origin.setupStartValues();
    }

    @Override // android.animation.Animator
    public void start() {
        this.origin.start();
    }

    public String toString() {
        return this.origin.toString();
    }

    private AnimatorTracker$AnimatorWrapMode$MyAnimator(Animator animator, String str) {
        this.origin = animator;
        this.taskName = str;
    }

    @Override // android.animation.Animator
    public Animator clone() {
        Animator animatorClone = this.origin.clone();
        o.f(animatorClone, "clone(...)");
        return animatorClone;
    }
}
