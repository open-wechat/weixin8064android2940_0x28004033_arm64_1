package com.tencent.mm.ui.chatting.component;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.ChattingFooterMoreBtnBar;

/* loaded from: classes6.dex */
public final class gf implements t60.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ hf f187437a;

    public gf(hf hfVar) {
        this.f187437a = hfVar;
    }

    public void a(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenMsgComponent", "isShow:" + z16, null);
        hf hfVar = this.f187437a;
        if (hfVar.f187506e == null) {
            View viewC = hfVar.f186947d.c(R.id.blo);
            hfVar.f187506e = viewC instanceof ChattingFooterMoreBtnBar ? (ChattingFooterMoreBtnBar) viewC : null;
            if (hfVar.f187506e == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenMsgComponent", "chatting_footer_more_btn_bar not found", null);
            }
        }
        if (!z16) {
            ChattingFooterMoreBtnBar chattingFooterMoreBtnBar = hfVar.f187506e;
            if (chattingFooterMoreBtnBar == null || chattingFooterMoreBtnBar.f186587h.getVisibility() == 8) {
                return;
            }
            chattingFooterMoreBtnBar.f186589m.remove(5);
            chattingFooterMoreBtnBar.f186587h.animate().alpha(0.0f).setDuration(500L).setListener(new com.tencent.mm.ui.chatting.z4(chattingFooterMoreBtnBar));
            return;
        }
        ChattingFooterMoreBtnBar chattingFooterMoreBtnBar2 = hfVar.f187506e;
        if (chattingFooterMoreBtnBar2 == null || chattingFooterMoreBtnBar2.f186587h.getVisibility() == 0) {
            return;
        }
        chattingFooterMoreBtnBar2.f186589m.add(5);
        chattingFooterMoreBtnBar2.f186587h.setVisibility(0);
        chattingFooterMoreBtnBar2.f186587h.animate().alpha(1.0f).setDuration(500L).setListener(null);
    }
}
