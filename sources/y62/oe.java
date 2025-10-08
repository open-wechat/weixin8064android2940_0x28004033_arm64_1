package y62;

import com.tencent.mm.autogen.events.FinderLiveStatusRefreshEvent;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.HashMap;
import wq4.jp1;
import wq4.v61;

/* loaded from: classes9.dex */
public final class oe extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f431415m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431415m = "Finder.LiveEventController";
    }

    public final void N3(long j16, int i16) {
        HashMap map;
        String str;
        qb2.nc ncVar = qb2.nc.f334681a;
        xd2.n nVar = qb2.nc.D;
        if (nVar == null || (map = nVar.f422712h) == null || (str = (String) map.get(Long.valueOf(j16))) == null) {
            return;
        }
        FinderLiveStatusRefreshEvent finderLiveStatusRefreshEvent = new FinderLiveStatusRefreshEvent();
        dl.ac acVar = finderLiveStatusRefreshEvent.f51642g;
        acVar.f212297a = str;
        acVar.f212298b = Long.valueOf(j16);
        acVar.f212299c = i16;
        com.tencent.mm.sdk.platformtools.m2.j(this.f431415m, "notifyBizLiveRefreshEvent exportId:" + str + ", liveId:" + j16 + ", liveStatus:" + i16, null);
        ah0.v.v(new ne(finderLiveStatusRefreshEvent));
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveEnd() {
        super.onLiveEnd();
        N3(((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0), 2);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        jp1 jp1Var;
        super.onLiveStart(v61Var);
        if (v61Var == null || (jp1Var = (jp1) v61Var.getCustom(3)) == null) {
            return;
        }
        N3(jp1Var.getLong(0), jp1Var.getInteger(2));
    }
}
