package gj4;

/* loaded from: classes3.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247553d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247554e;

    public y0(m mVar, String str) {
        this.f247554e = mVar;
        this.f247553d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247554e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247553d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSearchDataReady fail, ex = %s", e16.getMessage());
        }
    }
}
