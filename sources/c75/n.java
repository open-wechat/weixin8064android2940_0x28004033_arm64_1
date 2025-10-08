package c75;

import android.os.SystemClock;
import android.view.View;

/* loaded from: classes9.dex */
public final class n extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public long f20406a = SystemClock.elapsedRealtime();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f20407b;

    public n(v vVar) {
        this.f20407b = vVar;
    }

    @Override // s65.n0
    public boolean getAdditionalCondition(View target) {
        kotlin.jvm.internal.o.g(target, "target");
        return this.f20407b.a(target);
    }

    @Override // s65.n0
    public float getExposePercent(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return this.f20407b.b(view);
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return this.f20407b.c(view);
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        long jElapsedRealtime = 0;
        if (!z16 && this.f20406a != 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.f20406a;
        }
        long j18 = jElapsedRealtime;
        if (z16) {
            this.f20406a = SystemClock.elapsedRealtime();
        }
        this.f20407b.d(view, j16, j17, z16, j18);
    }
}
