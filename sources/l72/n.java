package l72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import qb2.dd;
import zd2.x0;

/* loaded from: classes3.dex */
public final class n extends d72.b {

    /* renamed from: m */
    public boolean f296385m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final void N3(boolean z16) {
        dd ddVarC3;
        if (this.f296385m == z16) {
            return;
        }
        this.f296385m = z16;
        m2.j("FinderLivePkGiftPkStatusCallerController", "#refreshGift isPkMode=" + z16, null);
        k kVar = (k) controller(k.class);
        if (kVar != null) {
            kVar.Q3();
            kVar.P3();
        }
        m mVar = (m) controller(m.class);
        if (mVar != null && (ddVarC3 = mVar.C3()) != null) {
            dd.f(ddVarC3, ((x0) mVar.business(x0.class)).f444317q.getLong(0), ((x0) mVar.business(x0.class)).f444313m, ((x0) mVar.business(x0.class)).f444321u, 1, null, 16, null);
        }
        o oVar = (o) controller(o.class);
        if (oVar != null) {
            oVar.N3(z16);
        }
        m72.f fVar = (m72.f) controller(m72.f.class);
        if (fVar != null) {
            m2.j("Finder.PkGiftForegroundPagController", "#onPkStatusChange " + z16, null);
            Map map = fVar.f303017n;
            if (!z16) {
                fVar.O3();
                ((LinkedHashMap) map).clear();
            } else {
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    fVar.S3((String) entry.getKey(), (String) ((oh5.o) entry.getValue()).f319915d, ((Number) ((oh5.o) entry.getValue()).f319916e).intValue());
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }
}
