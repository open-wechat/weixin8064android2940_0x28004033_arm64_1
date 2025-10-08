package gj4;

/* loaded from: classes3.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247525d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247526e;

    public v(m mVar, String str) {
        this.f247526e = mVar;
        this.f247525d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247526e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247525d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "onActivityStateChanged, ex = %s", e16.getMessage());
        }
    }
}
