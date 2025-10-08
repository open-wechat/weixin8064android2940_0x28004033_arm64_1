package d72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f208512d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(LiveRoomControllerStore liveRoomControllerStore) {
        super(0);
        this.f208512d = liveRoomControllerStore;
    }

    @Override // di5.a
    public Object invoke() {
        k0 k0Var;
        for (LiveRoomController liveRoomController : this.f208512d.getControllers()) {
            b bVar = liveRoomController instanceof b ? (b) liveRoomController : null;
            if (bVar != null && (k0Var = bVar.f208505i) != null) {
                k0Var.d(true);
                Iterator it = k0Var.a().iterator();
                while (it.hasNext()) {
                    ((c0) it.next()).b(8, 1);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
