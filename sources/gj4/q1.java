package gj4;

/* loaded from: classes3.dex */
public class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247497e;

    public q1(m mVar, String str) {
        this.f247497e = mVar;
        this.f247496d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247497e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247496d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onEmoticonIsChosen fail, ex = %s", e16.getMessage());
        }
    }
}
