package h72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f259629d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(LiveRoomControllerStore liveRoomControllerStore, boolean z16) {
        super(0);
        this.f259629d = liveRoomControllerStore;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet<LiveRoomController> controllers = this.f259629d.getControllers();
        ArrayList arrayList = new ArrayList();
        for (LiveRoomController liveRoomController : controllers) {
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
        }
        return oh5.f0.f319900a;
    }
}
