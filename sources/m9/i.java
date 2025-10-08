package m9;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* loaded from: classes12.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final long f303601a;

    /* renamed from: b, reason: collision with root package name */
    public final long f303602b;

    /* renamed from: c, reason: collision with root package name */
    public final TimeInterpolator f303603c;

    /* renamed from: d, reason: collision with root package name */
    public int f303604d;

    /* renamed from: e, reason: collision with root package name */
    public int f303605e;

    public i(long j16, long j17) {
        this.f303601a = 0L;
        this.f303602b = 300L;
        this.f303603c = null;
        this.f303604d = 0;
        this.f303605e = 1;
        this.f303601a = j16;
        this.f303602b = j17;
    }

    public void a(Animator animator) {
        animator.setStartDelay(this.f303601a);
        animator.setDuration(this.f303602b);
        animator.setInterpolator(b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.f303604d);
            valueAnimator.setRepeatMode(this.f303605e);
        }
    }

    public TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.f303603c;
        return timeInterpolator != null ? timeInterpolator : a.f303589b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f303601a == iVar.f303601a && this.f303602b == iVar.f303602b && this.f303604d == iVar.f303604d && this.f303605e == iVar.f303605e) {
            return b().getClass().equals(iVar.b().getClass());
        }
        return false;
    }

    public int hashCode() {
        long j16 = this.f303601a;
        int i16 = ((int) (j16 ^ (j16 >>> 32))) * 31;
        long j17 = this.f303602b;
        return ((((((i16 + ((int) ((j17 >>> 32) ^ j17))) * 31) + b().getClass().hashCode()) * 31) + this.f303604d) * 31) + this.f303605e;
    }

    public String toString() {
        return "\n" + i.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + this.f303601a + " duration: " + this.f303602b + " interpolator: " + b().getClass() + " repeatCount: " + this.f303604d + " repeatMode: " + this.f303605e + "}\n";
    }

    public i(long j16, long j17, TimeInterpolator timeInterpolator) {
        this.f303601a = 0L;
        this.f303602b = 300L;
        this.f303603c = null;
        this.f303604d = 0;
        this.f303605e = 1;
        this.f303601a = j16;
        this.f303602b = j17;
        this.f303603c = timeInterpolator;
    }
}
