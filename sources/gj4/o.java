package gj4;

/* loaded from: classes3.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247477d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247478e;

    public o(m mVar, String str) {
        this.f247478e = mVar;
        this.f247477d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247478e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247477d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "onDownloadStateChange, ex = %s", e16.getMessage());
        }
    }
}
