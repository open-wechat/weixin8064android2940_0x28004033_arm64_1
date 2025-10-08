package com.tencent.mm.plugin.finder.live.controller;

import bv4.n0;
import cj0.c;
import com.tencent.mm.autogen.events.FinderLiveShopMsgEvent;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.plugin.finder.live.view.kc;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.utils.TPGlobalEventNofication;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import md2.k4;
import qb2.vc;
import rf2.e;
import wq4.ku1;
import y62.ba;
import zd2.t4;
import zd2.v0;
import zd2.x0;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/finder/live/controller/LiveAnchorShopMsgDataController$initReceiveMsgListener$1", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/FinderLiveShopMsgEvent;", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class LiveAnchorShopMsgDataController$initReceiveMsgListener$1 extends IListener<FinderLiveShopMsgEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ba f105703d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAnchorShopMsgDataController$initReceiveMsgListener$1(ba baVar, kc kcVar) {
        super((k0) kcVar);
        this.f105703d = baVar;
        o.e(kcVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
        this.__eventId = 633350705;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        ArrayList<c> arrayList;
        FinderLiveShopMsgEvent event = (FinderLiveShopMsgEvent) iEvent;
        o.g(event, "event");
        k4 k4Var = k4.f304092a;
        ba baVar = this.f105703d;
        if (!k4Var.C1(baVar.getStore().getLiveRoomData())) {
            return false;
        }
        List list = event.f51637g.f214347a;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                c cVar = (c) obj;
                Long l16 = cVar.f23972e;
                if (l16 != null && l16.longValue() == ((x0) baVar.business(x0.class)).f444317q.getLong(0) && o.b(cVar.f23970c, ((v0) baVar.business(v0.class)).f444185n)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        StringBuilder sb6 = new StringBuilder("receive msg size = ");
        sb6.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        m2.j(baVar.f430287m, sb6.toString(), null);
        if (!(arrayList == null || arrayList.isEmpty())) {
            if (arrayList != null) {
                for (c cVar2 : arrayList) {
                    e eVarJd = ((v4) n0.c(v4.class)).Jd();
                    String clientMsgId = cVar2.f23978k;
                    o.f(clientMsgId, "clientMsgId");
                    eVarJd.f(clientMsgId);
                }
            }
            ku1 ku1Var = new ku1();
            ku1Var.set(3, Integer.valueOf(TPGlobalEventNofication.EVENT_ID_UPC_CHANGED));
            ku1Var.set(15, Boolean.TRUE);
            ku1Var.set(16, 1000);
            ((t4) baVar.business(t4.class)).f444091o.add(new vc(ku1Var));
        }
        return true;
    }
}
