package qz0;

import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.mm.plugin.account.bind.ui.BindGoogleContactUI;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public class i extends com.tencent.xweb.h1 {

    /* renamed from: a */
    public final /* synthetic */ BindGoogleContactUI f341043a;

    public i(BindGoogleContactUI bindGoogleContactUI) {
        this.f341043a = bindGoogleContactUI;
    }

    @Override // com.tencent.xweb.h1
    public boolean C(WebView webView, String str) {
        if (!str.toLowerCase().startsWith("weixin://private/googlegetcode")) {
            return this instanceof o02.h;
        }
        int i16 = BindGoogleContactUI.f68702t;
        BindGoogleContactUI bindGoogleContactUI = this.f341043a;
        bindGoogleContactUI.getClass();
        String strSubstring = str.substring(30);
        bindGoogleContactUI.O6();
        new q(bindGoogleContactUI, strSubstring).execute(new Void[0]);
        return true;
    }

    @Override // com.tencent.xweb.h1
    public void o(WebView webView, String str) {
        BindGoogleContactUI bindGoogleContactUI = this.f341043a;
        MMWebView mMWebView = bindGoogleContactUI.f68704f;
        if (mMWebView != null && mMWebView.getVisibility() != 0) {
            bindGoogleContactUI.f68704f.setVisibility(0);
            TextView textView = bindGoogleContactUI.f68705g;
            if (textView != null) {
                textView.setVisibility(4);
            }
        }
        bindGoogleContactUI.L6();
        if (webView != null) {
            String title = webView.getTitle();
            if (TextUtils.isEmpty(title)) {
                return;
            }
            if (!title.toLowerCase().contains(oa.b.SUCCESS)) {
                if (title.toLowerCase().contains("error")) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GoogleContact.BindGoogleContactUI", "failed." + title.substring(title.indexOf("=")), null);
                    return;
                }
                return;
            }
            MMWebView mMWebView2 = bindGoogleContactUI.f68704f;
            if (mMWebView2 != null) {
                mMWebView2.setVisibility(4);
            }
            yb0.l3 l3Var = (yb0.l3) bv4.n0.c(yb0.l3.class);
            MMWebView mMWebView3 = bindGoogleContactUI.f68704f;
            ((xb0.f4) l3Var).getClass();
            z8.i(mMWebView3, "weixin://private/googlegetcode", "document.getElementById('code').value", true);
        }
    }
}
