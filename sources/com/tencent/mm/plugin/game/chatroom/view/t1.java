package com.tencent.mm.plugin.game.chatroom.view;

import android.text.Spanned;

/* loaded from: classes9.dex */
public class t1 extends com.tencent.mm.ui.tools.q3 {
    public t1(GameChatCommentFooter gameChatCommentFooter, int i16, com.tencent.mm.ui.tools.o3 o3Var) {
        super(i16, o3Var);
    }

    @Override // com.tencent.mm.ui.tools.q3, android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        int i26;
        int length = spanned.length();
        com.tencent.mm.ui.tools.o3 o3Var = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2;
        int iE = length > i18 ? com.tencent.mm.ui.tools.q3.e(spanned.subSequence(0, i18).toString(), o3Var) : com.tencent.mm.ui.tools.q3.e(spanned.toString(), o3Var);
        int iE2 = spanned.length() > i19 ? com.tencent.mm.ui.tools.q3.e(spanned.subSequence(i19, spanned.length()).toString(), o3Var) : 0;
        int iE3 = com.tencent.mm.ui.tools.q3.e(charSequence.toString(), o3Var);
        int i27 = (1000 - iE) - iE2;
        int iA = com.tencent.mm.ui.tools.q3.a(charSequence.toString());
        if (iE + iE3 + iE2 <= 1000) {
            return charSequence;
        }
        int i28 = i27 - iA;
        return (i16 < 0 || charSequence.length() < (i26 = (i28 >= 0 ? i28 : 0) + i16)) ? "" : charSequence.subSequence(i16, i26);
    }
}
