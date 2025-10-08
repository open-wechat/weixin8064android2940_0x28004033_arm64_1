package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class d7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RoomStillNotifyMessageManagerUI f61201d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI) {
        super(0);
        this.f61201d = roomStillNotifyMessageManagerUI;
    }

    @Override // di5.a
    public Object invoke() throws ClassNotFoundException {
        int i16 = RoomStillNotifyMessageManagerUI.f60933q;
        RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI = this.f61201d;
        roomStillNotifyMessageManagerUI.getClass();
        d90.e1 e1Var = (d90.e1) bv4.n0.c(d90.e1.class);
        String string = roomStillNotifyMessageManagerUI.getString(R.string.lns);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String strN6 = roomStillNotifyMessageManagerUI.N6();
        kotlin.jvm.internal.o.f(strN6, "<get-roomId>(...)");
        ArrayList arrayList = roomStillNotifyMessageManagerUI.f60940n;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((com.tencent.mm.storage.d3) it.next()).h1());
        }
        Intent intentDa = ((c90.r0) e1Var).da(roomStillNotifyMessageManagerUI, string, strN6, arrayList2, ph5.p0.f327427d, true);
        intentDa.putExtra("block_contact", nt0.w1.s());
        intentDa.putExtra("max_limit_num", com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("RoomLimitWatchMemberMax"), 4) - arrayList.size());
        intentDa.putExtra("too_many_member_tip_string", roomStillNotifyMessageManagerUI.getString(R.string.i6k, String.valueOf(com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("RoomLimitWatchMemberMax"), 4))));
        intentDa.putExtra("too_many_member_tip_ok_string", roomStillNotifyMessageManagerUI.getString(R.string.vi));
        roomStillNotifyMessageManagerUI.startActivityForResult(intentDa, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomStillNotifyMessageManagerUI", "goToAddFollowerMember", null);
        return oh5.f0.f319900a;
    }
}
