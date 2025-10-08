package i05;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.ui.contact.privacy.ContactMgrOnlyChatUI;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes.dex */
public class g implements t1 {

    /* renamed from: a */
    public final /* synthetic */ ContactMgrOnlyChatUI f266026a;

    public g(ContactMgrOnlyChatUI contactMgrOnlyChatUI) {
        this.f266026a = contactMgrOnlyChatUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        ContactMgrOnlyChatUI contactMgrOnlyChatUI = this.f266026a;
        contactMgrOnlyChatUI.hideVKB();
        if (z16) {
            return;
        }
        String str2 = "https://" + w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/newreadtemplate?t=contact/faq1&wechat_real_lang=" + k2.f(contactMgrOnlyChatUI.getContext());
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str2);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        oq4.l.j(contactMgrOnlyChatUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
