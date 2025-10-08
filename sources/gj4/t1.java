package gj4;

/* loaded from: classes3.dex */
public class t1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247518d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247519e;

    public t1(m mVar, String str) {
        this.f247519e = mVar;
        this.f247518d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247519e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247518d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onUxOplogDataReady fail, ex = %s", e16.getMessage());
        }
    }
}
