package com.tencent.mm.plugin.label.ui.searchContact;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes.dex */
public final class s implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ContactManagerUI f134892a;

    public s(ContactManagerUI contactManagerUI) {
        this.f134892a = contactManagerUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        ContactManagerUI contactManagerUI = this.f134892a;
        contactManagerUI.hideVKB();
        if (z16) {
            return;
        }
        String str2 = "https://" + w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/newreadtemplate?t=contact/faq1&wechat_real_lang=" + k2.f(contactManagerUI.getContext());
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str2);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        oq4.l.j(contactManagerUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
