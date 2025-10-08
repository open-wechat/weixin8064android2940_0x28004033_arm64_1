package gj4;

/* loaded from: classes3.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247498d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247499e;

    public r(m mVar, String str) {
        this.f247499e = mVar;
        this.f247498d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247499e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247498d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "onScanWXDeviceResult, %s", e16.getMessage());
        }
    }
}
