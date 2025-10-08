package com.tencent.mm.ui.chatting.component;

import android.os.Bundle;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;

@ym.c(exportInterface = hx4.j0.class)
/* loaded from: classes7.dex */
public final class m8 extends a implements hx4.j0, com.tencent.mm.pluginsdk.ui.chat.o4 {

    /* renamed from: e */
    public nx4.c f187771e;

    /* renamed from: f */
    public ChatFooter f187772f;

    /* renamed from: g */
    public int f187773g = -1;

    /* renamed from: h */
    public zh1.x f187774h;

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        ChatFooter chatFooter = this.f187772f;
        if (chatFooter != null) {
            chatFooter.setOnFooterPanelSwitchListener(null);
        }
        this.f187772f = null;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
        this.f187771e = cVar;
        this.f187774h = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        BaseChattingUIFragment baseChattingUIFragment;
        Bundle arguments;
        BaseChattingUIFragment baseChattingUIFragment2;
        Bundle arguments2;
        BaseChattingUIFragment baseChattingUIFragment3;
        Bundle arguments3;
        zh1.x xVar = this.f187774h;
        if (xVar != null) {
            xVar.L(true);
        }
        zh1.x xVar2 = this.f187774h;
        if (xVar2 != null) {
            xVar2.t(131072);
        }
        nx4.c cVar = this.f187771e;
        int i16 = (cVar == null || (baseChattingUIFragment3 = cVar.f315264l) == null || (arguments3 = baseChattingUIFragment3.getArguments()) == null) ? 0 : arguments3.getInt("chat_from_scene", 0);
        nx4.c cVar2 = this.f187771e;
        boolean z16 = (cVar2 == null || (baseChattingUIFragment2 = cVar2.f315264l) == null || (arguments2 = baseChattingUIFragment2.getArguments()) == null) ? false : arguments2.getBoolean("key_can_show_message_float_ball", false);
        zh1.x xVar3 = this.f187774h;
        if (xVar3 != null && xVar3.j()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallComponent", "onChattingResume current is in QBFileViewPage", null);
        }
        if (i16 == 1 && z16) {
            zh1.x xVar4 = this.f187774h;
            if ((xVar4 == null || xVar4.j()) ? false : true) {
                zh1.x xVar5 = this.f187774h;
                if (xVar5 != null) {
                    xVar5.o(true);
                }
                zh1.x xVar6 = this.f187774h;
                if (xVar6 != null) {
                    xVar6.C(System.currentTimeMillis());
                }
                nx4.c cVar3 = this.f187771e;
                if (cVar3 != null && (baseChattingUIFragment = cVar3.f315264l) != null && (arguments = baseChattingUIFragment.getArguments()) != null) {
                    arguments.putBoolean("key_can_show_message_float_ball", false);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                zh1.x xVar7 = this.f187774h;
                if (xVar7 != null) {
                    xVar7.R(jCurrentTimeMillis, new l8(i16, z16, jCurrentTimeMillis));
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        zh1.x xVar = this.f187774h;
        if (xVar != null) {
            xVar.L(false);
        }
        zh1.x xVar2 = this.f187774h;
        if (xVar2 != null) {
            xVar2.c0(131072);
        }
    }
}
