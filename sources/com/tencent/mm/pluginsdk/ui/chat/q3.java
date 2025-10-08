package com.tencent.mm.pluginsdk.ui.chat;

import android.content.res.Resources;
import android.os.Message;
import android.view.ViewGroup;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;

/* loaded from: classes7.dex */
public class q3 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180181a;

    public q3(ChatFooter chatFooter) {
        this.f180181a = chatFooter;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) throws Resources.NotFoundException {
        if (message.what != 4097) {
            return;
        }
        ai4.l lVar = ChatFooter.f179661y5;
        ChatFooter chatFooter = this.f180181a;
        chatFooter.getClass();
        ViewGroup.LayoutParams layoutParams = chatFooter.f179765u.getLayoutParams();
        int bottom = chatFooter.f179765u.getBottom() - chatFooter.f179765u.getTop();
        if (chatFooter.o0()) {
            ChatFooterPanel chatFooterPanel = chatFooter.f179686f;
            if (chatFooterPanel != null) {
                chatFooterPanel.setVisibility(8);
            }
            chatFooter.setAppPanelVisible(8);
            chatFooter.f179765u.setVisibility(4);
        }
        if (bottom <= 3) {
            chatFooter.getClass();
            chatFooter.f179765u.setVisibility(4);
            chatFooter.y0(chatFooter.getKeyBordHeightPX());
            return;
        }
        layoutParams.height = Math.max(bottom - 60, 1);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "mBottomPanelAnim:bottomPanel height:" + layoutParams.height, null);
        chatFooter.f179765u.setLayoutParams(layoutParams);
        com.tencent.mm.sdk.platformtools.q3 q3Var = chatFooter.X4;
        q3Var.removeMessages(4097);
        q3Var.sendEmptyMessageDelayed(4097, 1);
    }
}
