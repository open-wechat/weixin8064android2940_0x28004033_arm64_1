package com.tencent.mm.pluginsdk.ui.chat;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.autogen.mmdata.rpt.AndroidChatInputStruct;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;

/* loaded from: classes7.dex */
public class r4 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final TextWatcher f180201d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f180202e = false;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180203f;

    public r4(ChatFooter chatFooter, TextWatcher textWatcher) {
        this.f180203f = chatFooter;
        this.f180201d = textWatcher;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        ChatFooter chatFooter = this.f180203f;
        if (!chatFooter.S2 && chatFooter.I1 && this.f180202e && editable.length() > 0) {
            this.f180202e = false;
            chatFooter.f179719m.setText(editable.subSequence(0, editable.length() - 1));
            if (chatFooter.f179719m.length() > 0) {
                chatFooter.f179724n.performClick();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "enter button, do send", null);
            }
            System.currentTimeMillis();
            return;
        }
        this.f180201d.afterTextChanged(editable);
        if (chatFooter.f179729o != null) {
            if (chatFooter.f179719m.getLineCount() > 1) {
                chatFooter.f179729o.setVisibility(0);
                chatFooter.f179729o.setText("" + editable.length() + "/140");
            } else {
                chatFooter.f179729o.setVisibility(8);
            }
        }
        boolean zK = ChatFooter.k(chatFooter, editable);
        if (!ChatFooter.l(chatFooter, zK)) {
            chatFooter.y(zK);
        }
        ChatFooterPanel chatFooterPanel = chatFooter.f179686f;
        if (chatFooterPanel != null) {
            chatFooterPanel.setSendButtonEnable(zK);
        }
        System.currentTimeMillis();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        this.f180201d.beforeTextChanged(charSequence, i16, i17, i18);
        System.currentTimeMillis();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        ChatFooter chatFooter = this.f180203f;
        if (!chatFooter.S2 && chatFooter.I1 && i17 == 0 && i16 == charSequence.length() - 1 && i18 == 1 && charSequence.charAt(charSequence.length() - 1) == '\n') {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "text changed, enter button", null);
            this.f180202e = true;
            return;
        }
        this.f180201d.onTextChanged(charSequence, i16, i17, i18);
        AndroidChatInputStruct androidChatInputStruct = chatFooter.f179761t2;
        androidChatInputStruct.f52389g++;
        androidChatInputStruct.f52387e = androidChatInputStruct.i();
        AndroidChatInputStruct androidChatInputStruct2 = chatFooter.f179761t2;
        if (androidChatInputStruct2.f52386d == 0) {
            androidChatInputStruct2.f52386d = androidChatInputStruct2.i();
        }
        ChatFooterPanel chatFooterPanel = chatFooter.f179686f;
        if (chatFooterPanel != null) {
            chatFooterPanel.setToSendText(chatFooter.f179719m.getText().toString());
        }
    }
}
