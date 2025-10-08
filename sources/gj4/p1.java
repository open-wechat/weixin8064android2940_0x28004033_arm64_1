package gj4;

/* loaded from: classes3.dex */
public class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247488e;

    public p1(m mVar, String str) {
        this.f247488e = mVar;
        this.f247487d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247488e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247487d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSearchImageListReady fail, ex = %s", e16.getMessage());
        }
    }
}
