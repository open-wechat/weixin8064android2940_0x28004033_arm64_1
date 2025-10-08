package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class g extends p53.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61246e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ChatroomInfoUI chatroomInfoUI, int i16, xp4.l3 l3Var) {
        super(i16, l3Var);
        this.f61246e = chatroomInfoUI;
    }

    @Override // p53.a
    public void a(View view) {
        Intent intent = new Intent();
        intent.setFlags(268435456);
        intent.setClassName(com.tencent.mm.sdk.platformtools.a3.f181960a, "com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
        intent.putExtra("rawUrl", "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fyt) + "/cgi-bin/newreadtemplate?t=work_wechat/about_group");
        oq4.l.j(this.f61246e, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
    }
}
