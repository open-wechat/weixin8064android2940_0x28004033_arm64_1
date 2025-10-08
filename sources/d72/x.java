package d72;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f208550d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f208551e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(LiveRoomControllerStore liveRoomControllerStore, ViewGroup viewGroup) {
        super(0);
        this.f208550d = liveRoomControllerStore;
        this.f208551e = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        for (LiveRoomController liveRoomController : this.f208550d.getControllers()) {
            liveRoomController.onViewUnmount(this.f208551e);
            b bVar = liveRoomController instanceof b ? (b) liveRoomController : null;
            if (bVar != null) {
                bVar.f208501e = null;
            }
        }
        return oh5.f0.f319900a;
    }
}
