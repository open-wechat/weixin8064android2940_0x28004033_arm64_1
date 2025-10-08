package d72;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.Iterator;
import qb2.nc;
import zd2.v0;

/* loaded from: classes3.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f208530d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(LiveRoomControllerStore liveRoomControllerStore) {
        super(0);
        this.f208530d = liveRoomControllerStore;
    }

    @Override // di5.a
    public Object invoke() {
        k0 k0Var;
        LiveRoomControllerStore liveRoomControllerStore = this.f208530d;
        for (LiveRoomController liveRoomController : liveRoomControllerStore.getControllers()) {
            b bVar = liveRoomController instanceof b ? (b) liveRoomController : null;
            if (bVar != null && (k0Var = bVar.f208505i) != null) {
                k0Var.d(false);
                Iterator it = k0Var.b().iterator();
                while (it.hasNext()) {
                    ((c0) it.next()).a(1);
                }
            }
        }
        if (((v0) liveRoomControllerStore.business(v0.class)).D1) {
            ((v0) liveRoomControllerStore.business(v0.class)).D1 = false;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = nc.f334687d;
            if (k0Var2 != null) {
                aj0.b bVar2 = aj0.b.S2;
                Bundle bundle = new Bundle();
                bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", ((v0) liveRoomControllerStore.business(v0.class)).D1);
                k0Var2.statusChange(bVar2, bundle);
            }
        }
        return oh5.f0.f319900a;
    }
}
