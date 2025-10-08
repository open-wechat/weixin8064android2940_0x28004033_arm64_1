package com.tencent.mm.ui.chatting;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.chatting.viewitems.gt;

/* loaded from: classes7.dex */
public class u5 extends q5 {
    @Override // com.tencent.mm.ui.chatting.q5
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        gt gtVar = (gt) view.getTag();
        Intent intent = new Intent();
        intent.putExtra("geta8key_username", cVar.v());
        intent.putExtra("rawUrl", gtVar.f191164v);
        oq4.l.j(cVar.g(), "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
