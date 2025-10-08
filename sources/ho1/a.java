package ho1;

import com.tencent.mm.autogen.events.AggressiveCleanCacheEvent;
import com.tencent.mm.sdk.event.IEvent;
import yr.k3;

/* loaded from: classes8.dex */
public final class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        AggressiveCleanCacheEvent event = (AggressiveCleanCacheEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        dl.l lVar = event.f51318g;
        if ((lVar.f213454a & 8) == 0 || lVar.f213455b) {
            return false;
        }
        k3 k3Var = (k3) bv4.n0.c(k3.class);
        k3Var.getClass();
        ((com.tencent.mm.plugin.appbrand.j0) k3Var).aa("ACTION_CLEAN_APPBRAND_COMMON_SPACE", false);
        ((com.tencent.mm.plugin.appbrand.j0) k3Var).aa("ACTION_CLEAN_ALL_APPBRAND_SPACE", false);
        return true;
    }
}
