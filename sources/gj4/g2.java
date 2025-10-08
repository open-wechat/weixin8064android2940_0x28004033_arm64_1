package gj4;

import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes3.dex */
public class g2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247386d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247387e;

    public g2(m mVar, String str) {
        this.f247387e = mVar;
        this.f247386d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            MMWebView mMWebView = this.f247387e.f247423a;
            if (mMWebView != null) {
                mMWebView.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247386d + ")", null);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "eval onMiniProgramData, ex = %s", e16);
        }
    }
}
