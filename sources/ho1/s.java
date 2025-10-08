package ho1;

import com.tencent.mm.autogen.events.BeforeAggressiveCleanCacheEvent;

/* loaded from: classes10.dex */
public final class s implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f263723g;

    public s(int i16) {
        this.f263723g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanService", "Start CleanCacheFileSystems task", null);
        l0.g(1, null, 2, null);
        BeforeAggressiveCleanCacheEvent beforeAggressiveCleanCacheEvent = new BeforeAggressiveCleanCacheEvent();
        int i16 = this.f263723g;
        dl.q0 q0Var = beforeAggressiveCleanCacheEvent.f51346g;
        q0Var.f213888a = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanService", "triggering BeforeAggressiveCleanCacheEvent with groupFlags " + q0Var.f213888a, null);
        beforeAggressiveCleanCacheEvent.e();
    }
}
