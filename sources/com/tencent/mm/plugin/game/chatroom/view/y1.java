package com.tencent.mm.plugin.game.chatroom.view;

import android.animation.ValueAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.c9;
import com.tencent.mm.pluginsdk.ui.chat.r7;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class y1 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ GameChatCommentFooter f130953d;

    public y1(GameChatCommentFooter gameChatCommentFooter) {
        this.f130953d = gameChatCommentFooter;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        GameChatCommentFooter gameChatCommentFooter = this.f130953d;
        a45.f fVarB = a45.f.b(gameChatCommentFooter.f130536m);
        fVarB.f1004f = 1;
        fVarB.f1003e = 1000;
        fVarB.f1005g = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2;
        fVarB.f999a = true;
        fVarB.d(new a2(gameChatCommentFooter));
        String string = gameChatCommentFooter.f130536m.getText().toString();
        GameChatCommentFooter.c(gameChatCommentFooter, string);
        boolean z16 = !x8.K0(string);
        if (z16 == gameChatCommentFooter.A) {
            return;
        }
        gameChatCommentFooter.A = z16;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) gameChatCommentFooter.f130538o.getLayoutParams();
        if (z16) {
            layoutParams.setMarginStart(is4.a.h(gameChatCommentFooter.getContext(), R.dimen.c9));
            gameChatCommentFooter.f130538o.setLayoutParams(layoutParams);
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setIntValues(0, gameChatCommentFooter.f130549z);
            valueAnimator.addUpdateListener(new u1(this));
            valueAnimator.setDuration(150L);
            valueAnimator.addListener(new v1(this));
            valueAnimator.start();
            return;
        }
        layoutParams.setMarginStart(is4.a.h(gameChatCommentFooter.getContext(), R.dimen.cn));
        gameChatCommentFooter.f130538o.setLayoutParams(layoutParams);
        ValueAnimator valueAnimator2 = new ValueAnimator();
        valueAnimator2.setIntValues(gameChatCommentFooter.f130549z, 0);
        valueAnimator2.addUpdateListener(new w1(this));
        valueAnimator2.setDuration(150L);
        valueAnimator2.addListener(new x1(this));
        valueAnimator2.start();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        String strValueOf = String.valueOf(charSequence);
        GameChatCommentFooter gameChatCommentFooter = this.f130953d;
        r7 r7Var = gameChatCommentFooter.f130542s;
        if (r7Var != null) {
            c9 c9Var = (c9) r7Var;
            c9Var.f179938j = true;
            c9Var.a(strValueOf, gameChatCommentFooter.F);
        }
        ChatFooterPanel chatFooterPanel = gameChatCommentFooter.f130541r;
        if (chatFooterPanel != null) {
            chatFooterPanel.setToSendText(gameChatCommentFooter.f130536m.getText().toString());
        }
    }
}
