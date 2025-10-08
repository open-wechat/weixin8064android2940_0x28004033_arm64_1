package gj4;

/* loaded from: classes3.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247361e;

    public d1(m mVar, String str) {
        this.f247361e = mVar;
        this.f247360d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247361e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247360d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onGetVertSearchEntriesData fail, ex = %s", e16.getMessage());
        }
    }
}
