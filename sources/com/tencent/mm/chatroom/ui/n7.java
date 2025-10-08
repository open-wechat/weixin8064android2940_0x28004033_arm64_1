package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class n7 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoomStillNotifyMessageManagerUI f61411d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f61412e;

    public n7(RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI, String str) {
        this.f61411d = roomStillNotifyMessageManagerUI;
        this.f61412e = str;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            int i17 = RoomStillNotifyMessageManagerUI.f60933q;
            RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI = this.f61411d;
            roomStillNotifyMessageManagerUI.getClass();
            StringBuilder sb6 = new StringBuilder("startRemoveFollowMember userName:");
            String str = this.f61412e;
            sb6.append(str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomStillNotifyMessageManagerUI", sb6.toString(), null);
            roomStillNotifyMessageManagerUI.f60941o = tw4.e1.P(roomStillNotifyMessageManagerUI.getContext(), roomStillNotifyMessageManagerUI.getString(R.string.f46545yv), roomStillNotifyMessageManagerUI.getString(R.string.gga), true, false, null);
            LinkedList linkedList = new LinkedList();
            Iterator it = roomStillNotifyMessageManagerUI.f60940n.iterator();
            while (it.hasNext()) {
                com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) it.next();
                if (!d3Var.h1().equals(str)) {
                    linkedList.add(d3Var.h1());
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomStillNotifyMessageManagerUI", "startRemoveFollowMember newFollowMemberList:" + linkedList, null);
            ma5.g gVarJ = new km.c(roomStillNotifyMessageManagerUI.N6(), linkedList).j();
            gVarJ.m(roomStillNotifyMessageManagerUI);
            gVarJ.s(new q7(roomStillNotifyMessageManagerUI, str));
        }
    }
}
