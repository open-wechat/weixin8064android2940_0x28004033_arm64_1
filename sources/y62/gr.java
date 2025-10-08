package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.hj0;
import wq4.hx1;

/* loaded from: classes.dex */
public final class gr extends d72.b {

    /* renamed from: m */
    public final String f430760m;

    /* renamed from: n */
    public final List f430761n;

    /* renamed from: o */
    public kotlinx.coroutines.q2 f430762o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430760m = "LivePromoteReportController";
        this.f430761n = Collections.synchronizedList(new LinkedList());
    }

    public final void N3(List list) {
        if (md2.k4.f304092a.A1()) {
            return;
        }
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = k0Var instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) k0Var : null;
        al2 reportObj = finderLiveVisitorPluginLayout != null ? finderLiveVisitorPluginLayout.getReportObj() : null;
        tb2.e liveRoomData = getStore().getLiveRoomData();
        hj0 hj0Var = new hj0();
        hj0Var.set(1, np2.c.e(B3()));
        hj0Var.set(0, Long.valueOf(((zd2.x0) liveRoomData.a(zd2.x0.class)).f444313m));
        hj0Var.set(2, ((zd2.x0) liveRoomData.a(zd2.x0.class)).f444322v);
        hx1 hx1Var = new hx1();
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(list);
        hx1Var.set(0, linkedList);
        hj0Var.set(7, hx1Var);
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        String str = x0Var != null ? x0Var.f444322v : null;
        ((dz0.d2) paVar).getClass();
        rg0.j1.d().g(new g32.u4(reportObj, 5, hj0Var, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O3(wq4.sd5 r11) {
        /*
            r10 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[report] extInfo = "
            r0.<init>(r1)
            java.lang.Class<zd2.c6> r1 = zd2.c6.class
            androidx.lifecycle.c1 r2 = r10.business(r1)
            zd2.c6 r2 = (zd2.c6) r2
            wq4.ix1 r2 = r2.f443672x1
            if (r2 == 0) goto L1e
            org.json.JSONObject r2 = ah0.b0.g(r2)
            if (r2 != 0) goto L20
        L1e:
            java.lang.String r2 = "null"
        L20:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = r10.f430760m
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            androidx.lifecycle.c1 r0 = r10.business(r1)
            zd2.c6 r0 = (zd2.c6) r0
            wq4.ix1 r0 = r0.f443672x1
            if (r0 == 0) goto L83
            r1 = 1
            int r4 = r0.getInteger(r1)
            r5 = 0
            if (r4 <= 0) goto L40
            goto L41
        L40:
            r1 = r5
        L41:
            if (r1 == 0) goto L44
            goto L45
        L44:
            r0 = r3
        L45:
            if (r0 == 0) goto L83
            boolean r1 = r0.getBoolean(r5)
            if (r1 != 0) goto L80
            java.util.List r1 = r10.f430761n
            r1.add(r11)
            kotlinx.coroutines.q2 r1 = r10.f430762o
            if (r1 == 0) goto L5a
            boolean r5 = r1.a()
        L5a:
            if (r5 != 0) goto L7b
            java.lang.String r1 = "no delay job, launch it"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore r1 = r10.getStore()
            tb2.e r1 = r1.getLiveRoomData()
            n82.b r4 = r1.f363005i
            r5 = 0
            r6 = 0
            y62.fr r7 = new y62.fr
            r7.<init>(r0, r10, r3)
            r8 = 3
            r9 = 0
            kotlinx.coroutines.q2 r0 = kotlinx.coroutines.l.d(r4, r5, r6, r7, r8, r9)
            r10.f430762o = r0
            goto L80
        L7b:
            java.lang.String r0 = "delay job running, so add to list enough"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
        L80:
            oh5.f0 r0 = oh5.f0.f319900a
            goto L84
        L83:
            r0 = r3
        L84:
            if (r0 != 0) goto L96
            java.lang.String r0 = "doReportInternal immediately"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r0.add(r11)
            r10.N3(r0)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.gr.O3(wq4.sd5):void");
    }

    public final void P3(String str) {
        StringBuilder sb6 = new StringBuilder("[reportAllItem] fromScene = ");
        sb6.append(str);
        sb6.append(", size = ");
        List list = this.f430761n;
        sb6.append(list.size());
        com.tencent.mm.sdk.platformtools.m2.j(this.f430760m, sb6.toString(), null);
        kotlin.jvm.internal.o.d(list);
        List list2 = list.isEmpty() ^ true ? list : null;
        if (list2 != null) {
            LinkedList linkedList = new LinkedList();
            linkedList.addAll(list2);
            N3(linkedList);
            list.clear();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        kotlinx.coroutines.q2 q2Var = this.f430762o;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        P3("onExitLive");
    }
}
