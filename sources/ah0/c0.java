package ah0;

import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes.dex */
public final class c0 extends f65.d {

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f3259d = new c0();

    @Override // f65.d
    public void a(Runnable runnable) {
        if (runnable != null) {
            ((t0) t0.f344539d).g(runnable);
        }
    }

    @Override // f65.d
    public void b(Runnable runnable, long j16) {
        if (runnable != null) {
            ((t0) t0.f344539d).j(runnable, j16);
        }
    }

    @Override // f65.d
    public void c() {
        m2.e("ThreadScheduler", "can not support", null);
    }

    @Override // f65.d
    public String d() {
        return "ThreadScheduler";
    }
}
