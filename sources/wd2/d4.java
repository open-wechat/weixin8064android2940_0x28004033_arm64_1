package wd2;

import android.os.MessageQueue;

/* loaded from: classes13.dex */
public final class d4 implements MessageQueue.IdleHandler {

    /* renamed from: d */
    public final /* synthetic */ e4 f390832d;

    public d4(e4 e4Var) {
        this.f390832d = e4Var;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        e4 e4Var = this.f390832d;
        if (!e4Var.B3()) {
            return false;
        }
        int size = e4Var.f390847d.size();
        if (!e4Var.f390848e || size >= 2) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePlayerFactory", "preloadIdleHandler: completed! preloadCount=" + e4Var.f390847d.size() + ", isInFinder=" + e4Var.f390848e, null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePlayerFactory", "preloadIdleHandler: start preload, currentSize=" + size + ", MAX_PRELOAD_COUNT=2", null);
        e4Var.f390847d.add(new yh0.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 0, true));
        return true;
    }
}
