package gj4;

/* loaded from: classes3.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247343d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247344e;

    public b1(m mVar, String str) {
        this.f247344e = mVar;
        this.f247343d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247344e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247343d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onNavBarShadowManuallyHidden fail, ex = %s", e16.getMessage());
        }
    }
}
