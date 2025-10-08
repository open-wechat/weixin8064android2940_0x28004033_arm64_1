package com.tencent.mm.chatroom.ui;

import android.content.Intent;

/* loaded from: classes7.dex */
public class t implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61530a;

    public t(ChatroomInfoUI chatroomInfoUI) {
        this.f61530a = chatroomInfoUI;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomInfoUI", "OpenLiteApp fail", null);
        Intent intent = new Intent();
        ChatroomInfoUI chatroomInfoUI = this.f61530a;
        intent.putExtra("k_username", chatroomInfoUI.B);
        intent.putExtra("showShare", false);
        intent.putExtra("rawUrl", String.format(com.tencent.mm.ui.p2.f196340a, 36));
        oq4.l.j(chatroomInfoUI, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomInfoUI", "OpenLiteApp success", null);
    }
}
