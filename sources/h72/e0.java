package h72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f259639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f259640e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(LiveRoomControllerStore liveRoomControllerStore, int i16) {
        super(0);
        this.f259639d = liveRoomControllerStore;
        this.f259640e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet<LiveRoomController> controllers = this.f259639d.getControllers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : controllers) {
            if (((LiveRoomController) obj) instanceof b0) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object obj2 = (LiveRoomController) it.next();
            b0 b0Var = obj2 instanceof b0 ? (b0) obj2 : null;
            if (b0Var != null) {
                ((d72.b) b0Var).f208502f = this.f259640e;
            }
        }
        return oh5.f0.f319900a;
    }
}
