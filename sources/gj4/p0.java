package gj4;

/* loaded from: classes3.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247485d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247486e;

    public p0(m mVar, String str) {
        this.f247486e = mVar;
        this.f247485d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247486e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247485d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onGetSmiley fail, ex = %s", e16.getMessage());
        }
    }
}
