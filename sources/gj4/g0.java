package gj4;

/* loaded from: classes3.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247383e;

    public g0(m mVar, String str) {
        this.f247383e = mVar;
        this.f247382d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247383e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247382d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onBackgroundAudioStateChange fail, ex = %s", e16.getMessage());
        }
    }
}
