package gj4;

/* loaded from: classes3.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247401d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247402e;

    public j0(m mVar, String str) {
        this.f247402e = mVar;
        this.f247401d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247402e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247401d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onArticleReadingBtnClicked fail, ex = %s", e16.getMessage());
        }
    }
}
