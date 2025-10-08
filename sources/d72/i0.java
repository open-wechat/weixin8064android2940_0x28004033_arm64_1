package d72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.List;

/* loaded from: classes3.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f208528d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(LiveRoomControllerStore liveRoomControllerStore) {
        super(0);
        this.f208528d = liveRoomControllerStore;
    }

    @Override // di5.a
    public Object invoke() {
        k0 k0Var;
        List<c0> listB;
        for (LiveRoomController liveRoomController : this.f208528d.getControllers()) {
            b bVar = liveRoomController instanceof b ? (b) liveRoomController : null;
            if (bVar != null && (k0Var = bVar.f208505i) != null && (listB = k0Var.b()) != null) {
                for (c0 c0Var : listB) {
                    c0Var.f208507a.forceHasOverlappingRendering(false);
                    c0Var.a(2);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
