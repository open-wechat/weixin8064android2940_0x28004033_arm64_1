package gj4;

/* loaded from: classes3.dex */
public class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247481d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247482e;

    public o1(m mVar, String str) {
        this.f247482e = mVar;
        this.f247481d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247482e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247481d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSearchSuggestionDataReady fail, ex = %s", e16.getMessage());
        }
    }
}
