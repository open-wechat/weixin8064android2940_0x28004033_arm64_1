package com.tencent.mm.pluginsdk.ui.chat;

import android.os.Message;

/* loaded from: classes7.dex */
public class b3 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179890a;

    public b3(ChatFooter chatFooter) {
        this.f179890a = chatFooter;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        Object obj;
        if (message.what != 1002) {
            return;
        }
        ChatFooter chatFooter = this.f179890a;
        if (chatFooter.f179719m == null || (obj = message.obj) == null) {
            return;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            chatFooter.f179719m.setAlpha(1.0f);
        } else {
            chatFooter.f179719m.setAlpha(0.5f);
        }
        chatFooter.w0(zBooleanValue);
    }
}
