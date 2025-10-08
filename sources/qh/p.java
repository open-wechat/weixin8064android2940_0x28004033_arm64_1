package qh;

import com.tencent.matrix.lifecycle.IBackgroundStatefulOwner;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class p {

    /* renamed from: a */
    public final q f336960a;

    /* renamed from: b */
    public final q f336961b;

    /* renamed from: c */
    public final q f336962c;

    /* renamed from: d */
    public final q f336963d;

    /* renamed from: e */
    public final boolean f336964e;

    /* renamed from: f */
    public final IBackgroundStatefulOwner f336965f;

    /* renamed from: g */
    public final long f336966g;

    /* renamed from: h */
    public final di5.l f336967h;

    public p(boolean z16, IBackgroundStatefulOwner bgStatefulOwner, long j16, long j17, long j18, long j19, long j26, int i16, di5.l callback) {
        kotlin.jvm.internal.o.g(bgStatefulOwner, "bgStatefulOwner");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f336964e = z16;
        this.f336965f = bgStatefulOwner;
        this.f336966g = j16;
        this.f336967h = callback;
        this.f336960a = new q(j17, i16, 0L);
        this.f336961b = new q(j18, i16, 0L);
        this.f336962c = new q(j26, i16, 0L);
        this.f336963d = new q(j19, i16, TimeUnit.MINUTES.toMillis(5L));
    }

    public String toString() {
        return "ProcessBgMemoryMonitorConfig(enable=" + this.f336964e + ", bgStatefulOwner=" + this.f336965f + ", checkInterval=" + this.f336966g + ", reportCallback=" + this.f336967h.getClass().getName() + ", javaThresholdByte=" + this.f336960a + ", nativeThresholdByte=" + this.f336961b + ", debugPssThresholdK=" + this.f336962c + ", amsPssThresholdK=" + this.f336963d + ')';
    }
}
