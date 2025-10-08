package gj4;

/* loaded from: classes3.dex */
public class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247463d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f247464e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f247465f;

    public m1(m mVar, String str, String str2) {
        this.f247465f = mVar;
        this.f247463d = str;
        this.f247464e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247465f.f247423a.evaluateJavascript("javascript:typeof WeixinJSBridge !== 'undefined' && WeixinJSBridge._handleMessageFromWeixin(" + this.f247463d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSendEventToJSBridge fail, event=%s, ex=%s", this.f247464e, e16.getMessage());
        }
    }
}
