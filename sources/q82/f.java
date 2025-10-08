package q82;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import oh5.f0;

/* loaded from: classes14.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f333632d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f333633e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f333634f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(LiveRoomControllerStore liveRoomControllerStore, String str, long j16) {
        super(0);
        this.f333632d = liveRoomControllerStore;
        this.f333633e = str;
        this.f333634f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet<LiveRoomController> controllers = this.f333632d.getControllers();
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
                bVar.X(this.f333633e, this.f333634f);
            }
        }
        return f0.f319900a;
    }
}
