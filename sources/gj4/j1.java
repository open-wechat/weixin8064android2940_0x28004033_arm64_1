package gj4;

/* loaded from: classes6.dex */
public class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247403d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247404e;

    public j1(m mVar, String str) {
        this.f247404e = mVar;
        this.f247403d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247404e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247403d + ")", new i1(this));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSearchWAWidgetReloadDataFinish fail, ex = %s", e16.getMessage());
        }
    }
}
