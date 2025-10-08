package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import java.text.SimpleDateFormat;

@ym.c(exportInterface = hx4.b0.class)
/* loaded from: classes7.dex */
class r6 extends a implements hx4.b0 {
    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        ChatFooter chatFooter;
        ChatFooterPanel chatFooterPanel;
        SimpleDateFormat simpleDateFormat = s44.r1.f351856a;
        if ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_text_state_is_conv_use_smiley_panel_and, v55.y.RepairerConfig_TextStatus_ConvSmileyPanelSwitch_Int, 0) == 1) || (chatFooter = ((n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class))).f187816e) == null || !com.tencent.mm.storage.d3.x4(this.f186947d.s().h1()) || (chatFooterPanel = chatFooter.getChatFooterPanel()) == null) {
            return;
        }
        chatFooterPanel.setShowSearch(false);
        chatFooterPanel.j();
    }

    @Override // hx4.b0
    public boolean E() {
        return com.tencent.mm.storage.d3.x4(this.f186947d.v());
    }
}
