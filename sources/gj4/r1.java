package gj4;

/* loaded from: classes3.dex */
public class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247502e;

    public r1(m mVar, String str) {
        this.f247502e = mVar;
        this.f247501d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247502e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247501d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onTeachSearchDataReady fail, ex = %s", e16.getMessage());
        }
    }
}
