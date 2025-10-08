package com.tencent.mm.pluginsdk.ui.chat;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes7.dex */
public class m2 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180101d;

    public m2(ChatFooter chatFooter) {
        this.f180101d = chatFooter;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (4 != i16 && 66 != keyEvent.getAction()) {
            return false;
        }
        ChatFooter chatFooter = this.f180101d;
        String string = chatFooter.D3.getText().toString();
        if (chatFooter.Q == null) {
            return true;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            chatFooter.Q.d(string);
        }
        chatFooter.Q.n();
        return true;
    }
}
