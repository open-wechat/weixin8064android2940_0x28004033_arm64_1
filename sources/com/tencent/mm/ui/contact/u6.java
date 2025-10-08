package com.tencent.mm.ui.contact;

import android.content.Intent;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class u6 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OnlyChatContactMgrUI f194258a;

    public u6(OnlyChatContactMgrUI onlyChatContactMgrUI) {
        this.f194258a = onlyChatContactMgrUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        OnlyChatContactMgrUI onlyChatContactMgrUI = this.f194258a;
        onlyChatContactMgrUI.hideVKB();
        if (z16) {
            return;
        }
        String str2 = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/newreadtemplate?t=contact/faq1&wechat_real_lang=" + com.tencent.mm.sdk.platformtools.k2.f(onlyChatContactMgrUI.getContext());
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str2);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        oq4.l.j(onlyChatContactMgrUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
