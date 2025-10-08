package gj4;

/* loaded from: classes3.dex */
public class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247378d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247379e;

    public f1(m mVar, String str) {
        this.f247379e = mVar;
        this.f247378d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247379e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247378d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onGetPoiInfoReturn fail, ex = %s", e16.getMessage());
        }
    }
}
