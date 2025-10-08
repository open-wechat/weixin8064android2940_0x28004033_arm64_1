package com.tencent.mm.pluginsdk.ui.chat;

import java.util.HashMap;

/* loaded from: classes7.dex */
public class t2 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180227d;

    public t2(ChatFooter chatFooter) {
        this.f180227d = chatFooter;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        ChatFooter chatFooter = this.f180227d;
        if (chatFooter.f179705i5 != m4.MODE_TRANS) {
            return true;
        }
        String str = (String) ((HashMap) chatFooter.f179713k5).get(Integer.valueOf(chatFooter.f179782w5));
        if (str == null) {
            str = "";
        }
        if (chatFooter.f179717l4.getVisibility() == 0) {
            return true;
        }
        chatFooter.D3.setText(str);
        chatFooter.D3.setSelection(str.length());
        return true;
    }
}
