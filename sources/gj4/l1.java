package gj4;

/* loaded from: classes3.dex */
public class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247418d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247419e;

    public l1(m mVar, String str) {
        this.f247419e = mVar;
        this.f247418d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247419e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247418d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSearchInputChange fail, ex = %s", e16.getMessage());
        }
    }
}
