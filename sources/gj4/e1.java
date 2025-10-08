package gj4;

/* loaded from: classes3.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247369d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247370e;

    public e1(m mVar, String str) {
        this.f247370e = mVar;
        this.f247369d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247370e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247369d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onChatSearchDataReady fail, ex = %s", e16.getMessage());
        }
    }
}
