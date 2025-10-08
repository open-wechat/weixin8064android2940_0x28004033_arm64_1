package com.tencent.mm.pluginsdk.ui.chat;

import android.content.res.Resources;
import android.os.Message;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class u2 implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180262d;

    public u2(ChatFooter chatFooter) {
        this.f180262d = chatFooter;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Resources.NotFoundException {
        if (message.what == 5000) {
            ChatFooter chatFooter = this.f180262d;
            com.tencent.mm.plugin.transvoice.model.g gVar = chatFooter.f179744q3;
            gVar.f165416n = 1;
            gVar.f165417o = System.currentTimeMillis();
            chatFooter.f179744q3.f165421s = 0;
            chatFooter.f179764t5.d();
            com.tencent.mm.plugin.transvoice.model.e eVar = chatFooter.f179746q5;
            if (eVar != null) {
                eVar.b(false, false);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0((String) ((HashMap) chatFooter.f179713k5).get(Integer.valueOf(chatFooter.f179782w5)))) {
                chatFooter.D3.setFocusable(true);
                chatFooter.D3.setFocusableInTouchMode(true);
                chatFooter.D3.requestFocus();
            }
            ChatFooter.d(chatFooter);
            chatFooter.f179740p5 = false;
        }
        return true;
    }
}
