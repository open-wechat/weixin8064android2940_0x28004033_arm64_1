package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class uc extends d72.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        Collections.synchronizedList(new ArrayList());
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        super.onLiveActivate();
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        ArrayList arrayList = new ArrayList();
        List list = ((zd2.t4) getStore().business(zd2.t4.class)).f444085f;
        kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
        arrayList.addAll(list);
        qb2.t4 t4Var = qb2.t4.f334939a;
        ah0.v.v(new qb2.p4(((zd2.x0) getStore().business(zd2.x0.class)).f444317q.getLong(0), arrayList));
        super.onLiveDeactivate();
    }
}
