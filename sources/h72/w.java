package h72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f259670d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(LiveRoomControllerStore liveRoomControllerStore) {
        super(0);
        this.f259670d = liveRoomControllerStore;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet<LiveRoomController> controllers = this.f259670d.getControllers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : controllers) {
            if (((LiveRoomController) obj) instanceof v) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object obj2 = (LiveRoomController) it.next();
            v vVar = obj2 instanceof v ? (v) obj2 : null;
            if (vVar != null) {
                vVar.J();
            }
        }
        return oh5.f0.f319900a;
    }
}
