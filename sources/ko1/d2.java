package ko1;

import com.tencent.mm.autogen.events.BeforeAggressiveCleanCacheEvent;
import dz0.w6;

/* loaded from: classes8.dex */
public final class d2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f291926d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f291927e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f291928f;

    public d2(f0 f0Var, kotlin.jvm.internal.h0 h0Var, int i16) {
        this.f291926d = f0Var;
        this.f291927e = h0Var;
        this.f291928f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BeforeAggressiveCleanCacheEvent beforeAggressiveCleanCacheEvent = new BeforeAggressiveCleanCacheEvent();
        int i16 = this.f291928f;
        dl.q0 q0Var = beforeAggressiveCleanCacheEvent.f51346g;
        q0Var.f213888a = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanCacheUI", "triggering BeforeAggressiveCleanCacheEvent with groupFlags " + q0Var.f213888a, null);
        beforeAggressiveCleanCacheEvent.e();
        if (this.f291926d.f291980f[5]) {
            ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            dl2.w.f214876a.a();
        }
        Runnable runnable = (Runnable) this.f291927e.f292782d;
        if (runnable != null) {
            runnable.run();
        }
    }
}
