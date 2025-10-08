package gj4;

/* loaded from: classes3.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247515e;

    public t(m mVar, String str) {
        this.f247515e = mVar;
        this.f247514d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247515e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247514d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "onWXDeviceBluetoothStateChange, %s", e16.getMessage());
        }
    }
}
