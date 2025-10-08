package gj4;

/* loaded from: classes3.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247541e;

    public w(m mVar, String str) {
        this.f247541e = mVar;
        this.f247540d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247541e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247540d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "onActivityStateChanged, ex = %s", e16.getMessage());
        }
    }
}
