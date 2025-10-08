package h72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f259652d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l92.b f259653e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(LiveRoomControllerStore liveRoomControllerStore, l92.b bVar) {
        super(0);
        this.f259652d = liveRoomControllerStore;
        this.f259653e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet<LiveRoomController> controllers = this.f259652d.getControllers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : controllers) {
            if (((LiveRoomController) obj) instanceof c) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object obj2 = (LiveRoomController) it.next();
            c cVar = obj2 instanceof c ? (c) obj2 : null;
            if (cVar != null) {
                cVar.O1(this.f259653e);
            }
        }
        return oh5.f0.f319900a;
    }
}
