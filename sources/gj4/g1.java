package gj4;

/* loaded from: classes3.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247384d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247385e;

    public g1(m mVar, String str) {
        this.f247385e = mVar;
        this.f247384d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247385e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247384d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onFocusSearchInput fail, ex = %s", e16.getMessage());
        }
    }
}
