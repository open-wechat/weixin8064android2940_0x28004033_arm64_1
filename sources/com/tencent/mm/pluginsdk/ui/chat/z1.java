package com.tencent.mm.pluginsdk.ui.chat;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import android.widget.Button;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class z1 implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180354a;

    public z1(ChatFooter chatFooter) {
        this.f180354a = chatFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        ChatFooter chatFooter = this.f180354a;
        chatFooter.G1 = 1;
        chatFooter.W0(true);
        chatFooter.f179734p.setVisibility(8);
        chatFooter.w0(true);
        chatFooter.i1(R.drawable.f38041o3);
        try {
            chatFooter.f179719m.m(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChatFooter", e16, "", new Object[0]);
        }
        chatFooter.f179761t2.f52391i++;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        ChatFooter chatFooter = this.f180354a;
        chatFooter.G1 = 1;
        chatFooter.W0(true);
        chatFooter.f179734p.setVisibility(8);
        chatFooter.w0(true);
        chatFooter.i1(R.drawable.f38041o3);
        InputConnection inputConnection = chatFooter.f179719m.getInputConnection();
        if (inputConnection != null) {
            inputConnection.sendKeyEvent(new KeyEvent(0, 67));
            inputConnection.sendKeyEvent(new KeyEvent(1, 67));
        }
        chatFooter.f179761t2.f52391i--;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "onToSendTextEnable: %s", Boolean.valueOf(z16));
        ChatFooter chatFooter = this.f180354a;
        if (chatFooter.O1 == 2) {
            chatFooter.G1 = 1;
            chatFooter.W0(true);
            chatFooter.f179734p.setVisibility(8);
            chatFooter.i1(R.drawable.f38041o3);
            if (chatFooter.f179719m != null) {
                chatFooter.setToSendTextColor(z16);
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
        ChatFooter chatFooter = this.f180354a;
        chatFooter.G1 = 1;
        chatFooter.C.setVisibility(0);
        chatFooter.f179796z.setVisibility(0);
        chatFooter.f179734p.setVisibility(8);
        chatFooter.w0(true);
        chatFooter.i1(R.drawable.f38041o3);
        Button button = chatFooter.f179724n;
        if (button != null) {
            button.performClick();
        }
    }
}
