package gj4;

/* loaded from: classes3.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247336d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247337e;

    public a1(m mVar, String str) {
        this.f247337e = mVar;
        this.f247336d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247337e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247336d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onCurrentLocationReady fail, ex = %s", e16.getMessage());
        }
    }
}
