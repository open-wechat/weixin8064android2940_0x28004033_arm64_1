package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.autogen.mmdata.rpt.GroupLiveShareCardStruct;

/* loaded from: classes7.dex */
public class ze implements nh0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nx4.c f193193a;

    public ze(nx4.c cVar) {
        this.f193193a = cVar;
    }

    @Override // nh0.a
    public void a(long j16, int i16) {
        if (j16 == j16 && i16 == 0) {
            com.tencent.mm.ui.report.g0 g0Var = com.tencent.mm.ui.report.g0.f196499a;
            String strV = this.f193193a.v();
            GroupLiveShareCardStruct groupLiveShareCardStruct = new GroupLiveShareCardStruct();
            groupLiveShareCardStruct.f55542d = groupLiveShareCardStruct.b("ChatName", strV, true);
            groupLiveShareCardStruct.f55544f = 2L;
            groupLiveShareCardStruct.f55545g = System.currentTimeMillis();
            groupLiveShareCardStruct.f55546h = groupLiveShareCardStruct.b("LiveIDList", String.valueOf(j16), true);
            boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_chat_room_live_card_flashing, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveExptConfig", "ChatRoomCardFlashingSwitch: " + zNa, null);
            groupLiveShareCardStruct.f55543e = zNa ? 1L : 2L;
            groupLiveShareCardStruct.k();
        }
    }
}
