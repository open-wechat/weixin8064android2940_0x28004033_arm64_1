package gj4;

/* loaded from: classes3.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247484e;

    public p(m mVar, String str) {
        this.f247484e = mVar;
        this.f247483d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247484e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247483d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "onDownloadStateChange, ex = %s", e16.getMessage());
        }
    }
}
