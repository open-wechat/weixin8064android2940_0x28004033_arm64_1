package d72;

import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f208526d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(LiveRoomControllerStore liveRoomControllerStore) {
        super(0);
        this.f208526d = liveRoomControllerStore;
    }

    @Override // di5.a
    public Object invoke() {
        k0 k0Var;
        k0 k0Var2;
        List listB;
        for (LiveRoomController liveRoomController : this.f208526d.getControllers()) {
            boolean z16 = liveRoomController instanceof b;
            b bVar = z16 ? (b) liveRoomController : null;
            if (bVar != null && (k0Var2 = bVar.f208505i) != null && (listB = k0Var2.b()) != null) {
                Iterator it = listB.iterator();
                while (it.hasNext()) {
                    View view = ((c0) it.next()).f208507a;
                    view.forceHasOverlappingRendering(view.hasOverlappingRendering());
                }
            }
            b bVar2 = z16 ? (b) liveRoomController : null;
            if (bVar2 != null && (k0Var = bVar2.f208505i) != null) {
                k0Var.c(false);
            }
        }
        return oh5.f0.f319900a;
    }
}
