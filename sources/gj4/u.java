package gj4;

/* loaded from: classes3.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247521d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247522e;

    public u(m mVar, String str) {
        this.f247522e = mVar;
        this.f247521d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247522e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247521d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "onWXDeviceLanStateChange, %s", e16.getMessage());
        }
    }
}
