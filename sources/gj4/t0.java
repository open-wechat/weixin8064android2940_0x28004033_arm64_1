package gj4;

/* loaded from: classes3.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247516d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247517e;

    public t0(m mVar, String str) {
        this.f247517e = mVar;
        this.f247516d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247517e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247516d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "doCallback, ex = %s", e16.getMessage());
        }
    }
}
