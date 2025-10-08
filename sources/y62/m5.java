package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.c52;
import wq4.d52;

/* loaded from: classes.dex */
public final class m5 extends d72.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        c52 c52Var = new c52();
        LinkedList linkedList = new LinkedList();
        h82.a0 a0Var = h82.a0.f259810a;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(h82.a0.f259812c);
        linkedList.addAll(arrayList);
        c52Var.set(0, linkedList);
        if (qa5.i.f334114a == 0) {
            qa5.i.f334114a = 2014100;
        }
        c52Var.set(1, Long.valueOf(qa5.i.f334114a));
        qb2.nc.f334695h.e(18, c52Var, new l5(d52.class), false);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        qb2.nc.f334695h.f(18);
    }
}
