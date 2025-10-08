package com.tencent.mm.ui.chatting.component;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes6.dex */
public class wb implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ xb f188297d;

    public wb(xb xbVar) {
        this.f188297d = xbVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        xb xbVar = this.f188297d;
        xbVar.getClass();
        if (itemId == 1) {
            Intent intent = new Intent();
            intent.putExtra("k_username", xbVar.f188336e.f186947d.v());
            intent.putExtra("showShare", false);
            intent.putExtra("rawUrl", String.format(com.tencent.mm.ui.p2.f196340a, 36));
            oq4.l.j(xbVar.f188336e.f186947d.g(), "webview", ".ui.tools.WebViewUI", intent, null);
        }
    }
}
