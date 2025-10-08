package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import wq4.ej1;
import wq4.g21;
import wq4.kr2;
import wq4.v61;

/* loaded from: classes.dex */
public final class ba extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public final String f430287m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430287m = "LiveAnchorShopMsgDataController";
    }

    public final void N3(String str, Long l16) {
        md2.k4 k4Var = md2.k4.f304092a;
        if (k4Var.C1(getStore().getLiveRoomData())) {
            boolean z16 = ((zd2.v0) business(zd2.v0.class)).L;
            if (l16 != null) {
                long jLongValue = l16.longValue();
                zd2.v0 v0Var = (zd2.v0) business(zd2.v0.class);
                xb5.h[] hVarArr = xb5.h.f422277d;
                v0Var.L = ah0.v.z(jLongValue, 2);
                com.tencent.mm.sdk.platformtools.m2.j(this.f430287m, "[checkEnableAndInsertRedDot] scene = " + str + ", flag = " + l16 + ", enableAnchorAskProduction = " + ((zd2.v0) business(zd2.v0.class)).L, null);
            }
            if (z16 || !k4Var.q(getStore().getLiveRoomData())) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            kr2 kr2Var = new kr2();
            kr2Var.f403372d = 1;
            kr2Var.f403376h = 1;
            kr2Var.f403377i = "anchorlive.more.commentmanage";
            kr2Var.f403378m = "anchorlive.bottom.tools";
            kr2Var.f403385t = 1;
            arrayList.add(kr2Var);
            kr2 kr2Var2 = new kr2();
            kr2Var2.f403376h = 2;
            kr2Var2.f403377i = "anchorlive.bottom.tools";
            arrayList.add(kr2Var2);
            xc2.e.f422337a.i(24005, arrayList, "live_more_comment_management");
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        ej1 ej1Var;
        super.onLiveMsg(g21Var);
        N3("onLiveMsg", (g21Var == null || (ej1Var = (ej1) g21Var.getCustom(33)) == null) ? null : Long.valueOf(ej1Var.getLong(5)));
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        ej1 ej1Var;
        super.onLiveStart(v61Var);
        N3("onLiveStart", (v61Var == null || (ej1Var = (ej1) v61Var.getCustom(68)) == null) ? null : Long.valueOf(ej1Var.getLong(5)));
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
    }
}
