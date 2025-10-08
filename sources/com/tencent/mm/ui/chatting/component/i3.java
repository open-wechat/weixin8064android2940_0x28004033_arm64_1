package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes9.dex */
public final class i3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j3 f187529d;

    public i3(j3 j3Var) {
        this.f187529d = j3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j3 j3Var = this.f187529d;
        int iM = j3Var.f186947d.m();
        int iJ = j3Var.f186947d.j() - iM;
        int iN = j3Var.f186947d.n() - iM;
        if (iJ < 0 || iJ > iN) {
            com.tencent.mm.sdk.platformtools.m2.e("ChattingFinderLiveNotifyComponent", "tryRefresh error,index start:%d,end:%d", Integer.valueOf(iJ), Integer.valueOf(iN));
            j3Var.f187562f = true;
            return;
        }
        BaseChattingUIFragment baseChattingUIFragment = j3Var.f186947d.f315264l;
        ChattingUIFragment chattingUIFragment = baseChattingUIFragment instanceof ChattingUIFragment ? (ChattingUIFragment) baseChattingUIFragment : null;
        if (chattingUIFragment == null) {
            return;
        }
        hx4.w wVar = chattingUIFragment.f186639s;
        LinkedList linkedList = new LinkedList();
        com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) wVar;
        int count = kVar.getCount();
        if (iJ <= iN) {
            while (iJ < count) {
                com.tencent.mm.storage.i8 item = kVar.getItem(iJ);
                if (item != null && item.getType() == 1075839025) {
                    Map mapC = com.tencent.mm.sdk.platformtools.da.c(item.j(), "msg", null);
                    int iD1 = com.tencent.mm.sdk.platformtools.x8.D1((String) mapC.get(".msg.appmsg.extinfo.notifymsg.live_widget.status"), 0);
                    String str = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.tips_id");
                    if (str == null) {
                        str = "";
                    }
                    boolean zAa = ((com.tencent.mm.feature.finder.live.j6) ((s00.b1) bv4.n0.c(s00.b1.class))).aa(item.getMsgId(), 4);
                    if (zAa) {
                        com.tencent.mm.sdk.platformtools.m2.j("ChattingFinderLiveNotifyComponent", "can not add to refresh, tipsId = " + str + " ,status = " + iD1 + "notRefresh = " + zAa, null);
                        ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
                        v52.g2 g2Var = v52.g2.f378474a;
                        v52.g2.f378475b.remove(str);
                    } else {
                        linkedList.add(item);
                    }
                }
                if (iJ == iN) {
                    break;
                } else {
                    iJ++;
                }
            }
        }
        ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
        v52.g2.f378474a.a(linkedList);
    }
}
