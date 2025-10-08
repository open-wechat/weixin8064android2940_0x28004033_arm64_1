package com.tencent.mm.ui.report;

import com.tencent.mm.autogen.mmdata.rpt.GroupLiveSessionExposeStruct;
import com.tencent.mm.autogen.mmdata.rpt.GroupLiveTipsBarUserActionStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.p3;
import java.util.HashSet;
import rn0.q;
import xi0.o;

/* loaded from: classes7.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f196499a = new g0();

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f196500b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    public static final HashSet f196501c = new HashSet();

    public final void a(p3 con, int i16) {
        o oVar;
        kotlin.jvm.internal.o.g(con, "con");
        String strJ = con.j();
        boolean z16 = x8.f182599a;
        q qVarU = q.u(strJ);
        if (qVarU != null && qVarU.f347435i == 60 && con.S0() == 0 && (oVar = (o) qVarU.x(o.class)) != null) {
            long j16 = Long.parseLong(oVar.f423964b);
            String strL1 = con.l1();
            kotlin.jvm.internal.o.d(strL1);
            f196501c.add(Long.valueOf(j16));
            GroupLiveSessionExposeStruct groupLiveSessionExposeStruct = new GroupLiveSessionExposeStruct();
            groupLiveSessionExposeStruct.f55536d = groupLiveSessionExposeStruct.b("ChatName", strL1, true);
            groupLiveSessionExposeStruct.f55539g = System.currentTimeMillis();
            boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_chat_list_show_live, false);
            m2.j("MicroMsg.LiveExptConfig", "ChatListShowFlashingSwitch: " + zNa, null);
            groupLiveSessionExposeStruct.f55537e = zNa ? 3L : 2L;
            groupLiveSessionExposeStruct.f55538f = 1L;
            groupLiveSessionExposeStruct.f55540h = groupLiveSessionExposeStruct.b("LiveIDList", String.valueOf(j16), true);
            groupLiveSessionExposeStruct.f55541i = i16;
            groupLiveSessionExposeStruct.k();
        }
    }

    public final void b(String chatName, long j16, String actionToLiveId, long j17, long j18) {
        kotlin.jvm.internal.o.g(chatName, "chatName");
        kotlin.jvm.internal.o.g(actionToLiveId, "actionToLiveId");
        GroupLiveTipsBarUserActionStruct groupLiveTipsBarUserActionStruct = new GroupLiveTipsBarUserActionStruct();
        groupLiveTipsBarUserActionStruct.f55547d = groupLiveTipsBarUserActionStruct.b("ChatName", chatName, true);
        groupLiveTipsBarUserActionStruct.f55548e = j16;
        groupLiveTipsBarUserActionStruct.f55549f = groupLiveTipsBarUserActionStruct.b("ActionToLiveId", actionToLiveId, true);
        groupLiveTipsBarUserActionStruct.f55550g = j17;
        groupLiveTipsBarUserActionStruct.f55551h = j18;
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_chat_room_live_bar_flashing, false);
        m2.j("MicroMsg.LiveExptConfig", "ChatRoomBarFlashingSwitch: " + zNa, null);
        groupLiveTipsBarUserActionStruct.f55552i = zNa ? 1 : 2;
        groupLiveTipsBarUserActionStruct.k();
    }
}
