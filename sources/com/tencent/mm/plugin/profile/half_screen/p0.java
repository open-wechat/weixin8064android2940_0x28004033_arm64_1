package com.tencent.mm.plugin.profile.half_screen;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes.dex */
public final class p0 implements t1 {

    /* renamed from: a */
    public final /* synthetic */ ModPermissionUI f144747a;

    public p0(ModPermissionUI modPermissionUI) {
        this.f144747a = modPermissionUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("https://");
        sb6.append(w9.a(R.string.fyn));
        sb6.append("/cgi-bin/mmsupport-bin/newreadtemplate?t=contact/faq1&wechat_real_lang=");
        ModPermissionUI modPermissionUI = this.f144747a;
        sb6.append(k2.f(modPermissionUI));
        String string = sb6.toString();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", string);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        oq4.l.j(modPermissionUI, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
