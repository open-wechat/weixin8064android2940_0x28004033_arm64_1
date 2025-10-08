package bh3;

import com.tencent.mm.plugin.qqmail.ui.MailWebViewUI;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;

/* loaded from: classes6.dex */
public class u2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f16128d;

    /* renamed from: e */
    public final /* synthetic */ w2 f16129e;

    public u2(w2 w2Var, String str) {
        this.f16129e = w2Var;
        this.f16128d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        MailWebViewUI mailWebViewUI = this.f16129e.f16141a;
        MMWebView mMWebView = mailWebViewUI.f145695e;
        if (mMWebView == null || (str = this.f16128d) == null) {
            return;
        }
        String str2 = mailWebViewUI.f145696f;
        if (str2 == null) {
            mMWebView.loadData(str, "text/html", ProtocolPackage.ServerEncoding);
        } else {
            mMWebView.loadDataWithBaseURL(str2, str, "text/html", ProtocolPackage.ServerEncoding, null);
        }
    }
}
