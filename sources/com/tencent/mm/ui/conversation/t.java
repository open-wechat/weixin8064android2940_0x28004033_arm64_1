package com.tencent.mm.ui.conversation;

import android.content.res.Resources;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import com.tencent.mm.ui.te;

/* loaded from: classes9.dex */
public class t implements com.tencent.mm.ui.tools.sb {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f195209a;

    public t(u uVar) {
        this.f195209a = uVar;
    }

    @Override // com.tencent.mm.ui.tools.sb
    public void a() throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseConversationUI", "[onDrawed]", null);
        u uVar = this.f195209a;
        uVar.f195232a.onDrawStart = System.currentTimeMillis();
        BaseConversationUI baseConversationUI = uVar.f195232a;
        if (baseConversationUI.chattingFragmet == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseConversationUI", "chattingFragmet is null!", null);
            return;
        }
        boolean zP0 = baseConversationUI.chattingFragmet.p0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseConversationUI", "[onDrawed] isReadyToStartAnim:%s ", Boolean.valueOf(zP0));
        if (zP0) {
            baseConversationUI.chattingFragmet.w0();
            ChattingUIFragment chattingUIFragment = baseConversationUI.chattingFragmet;
            chattingUIFragment.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseChattingUIFragment", "onDrawReadyForAnimStart called", null);
            ((hy4.i) ((hy4.u) ((hz4.e) chattingUIFragment.h0()).f265890a).f265768e).a();
            te.f196678d.c();
            baseConversationUI.startChattingViewAnimation();
            baseConversationUI.chattingView.setOndispatchDraw(null);
        }
    }
}
