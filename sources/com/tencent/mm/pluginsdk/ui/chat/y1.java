package com.tencent.mm.pluginsdk.ui.chat;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;

/* loaded from: classes7.dex */
public class y1 implements com.tencent.mm.pluginsdk.ui.m1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180334a;

    public y1(ChatFooter chatFooter) {
        this.f180334a = chatFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.m1
    public void a(int i16) {
        ChatFooter chatFooter = this.f180334a;
        if (chatFooter.Q1 == null) {
            chatFooter.b0();
        }
        int i17 = chatFooter.f179687f2;
        chatFooter.U1 = i17 + i16;
        ChattingScrollLayout chattingScrollLayout = chatFooter.Q1;
        if (chattingScrollLayout != null) {
            chattingScrollLayout.f179814f = i17 + i16;
            for (int i18 = 0; i18 < chattingScrollLayout.getChildCount(); i18++) {
                View childAt = chattingScrollLayout.getChildAt(i18);
                if (childAt != chattingScrollLayout.f179820o) {
                    childAt.setTranslationY(-r1);
                }
            }
            chattingScrollLayout.b(false, false);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.m1
    public void b(boolean z16) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "finished sliding emoji panel, expanded = %s", Boolean.valueOf(z16));
        ChatFooter chatFooter = this.f180334a;
        chatFooter.y0(chatFooter.getKeyBordHeightPX());
        ChatFooterPanel chatFooterPanel = chatFooter.f179686f;
        if (chatFooterPanel != null) {
            chatFooterPanel.setExpandedForReport(z16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.m1
    public void c(int i16, int i17, int i18, int i19) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.m1
    public void d() {
        ChattingScrollLayout chattingScrollLayout;
        ChatFooter chatFooter = this.f180334a;
        chatFooter.Q1.getHeight();
        int i16 = chatFooter.f179677d2;
        chatFooter.C.getMeasuredHeight();
        com.tencent.mm.pluginsdk.ui.n1 n1Var = chatFooter.f179701i;
        if (n1Var == null || (chattingScrollLayout = chatFooter.Q1) == null || chatFooter.C == null) {
            return;
        }
        ((s65.f0) n1Var).b(chattingScrollLayout.getHeight(), chatFooter.f179677d2, chatFooter.C.getMeasuredHeight());
    }

    @Override // com.tencent.mm.pluginsdk.ui.m1
    public void e(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.m1
    public void f(boolean z16) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "start sliding emoji panel, expanded = %s", Boolean.valueOf(z16));
        ChatFooter chatFooter = this.f180334a;
        chatFooter.y0(chatFooter.getKeyBordHeightPX());
    }
}
