package q82;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import oh5.f0;

/* loaded from: classes14.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f333630d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f333631e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(LiveRoomControllerStore liveRoomControllerStore, String str) {
        super(0);
        this.f333630d = liveRoomControllerStore;
        this.f333631e = str;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet<LiveRoomController> controllers = this.f333630d.getControllers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : controllers) {
            if (((LiveRoomController) obj) instanceof b) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object obj2 = (LiveRoomController) it.next();
            b bVar = obj2 instanceof b ? (b) obj2 : null;
            if (bVar != null) {
                bVar.v0(this.f333631e);
            }
        }
        return f0.f319900a;
    }
}
