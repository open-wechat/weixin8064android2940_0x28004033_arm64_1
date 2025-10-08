package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.he0;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import wq4.al2;

/* loaded from: classes3.dex */
public final class kt implements wb2.a {

    /* renamed from: a */
    public final /* synthetic */ mt f431135a;

    /* renamed from: b */
    public final /* synthetic */ LiveRoomControllerStore f431136b;

    public kt(mt mtVar, LiveRoomControllerStore liveRoomControllerStore) {
        this.f431135a = mtVar;
        this.f431136b = liveRoomControllerStore;
    }

    public void a() {
        he0 he0Var = (he0) this.f431135a.E3(he0.class);
        if (he0Var != null) {
            he0Var.s1(true);
        }
    }

    public tb2.e b() {
        return this.f431136b.getLiveRoomData();
    }

    public al2 c() {
        com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f431135a.f208501e;
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = kcVar instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) kcVar : null;
        if (finderLiveVisitorPluginLayout != null) {
            return finderLiveVisitorPluginLayout.getReportObj();
        }
        return null;
    }
}
