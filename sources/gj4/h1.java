package gj4;

/* loaded from: classes3.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247388d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247389e;

    public h1(m mVar, String str) {
        this.f247389e = mVar;
        this.f247388d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247389e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247388d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSearchWAWidgetOnTapCallback fail, ex = %s", e16.getMessage());
        }
    }
}
