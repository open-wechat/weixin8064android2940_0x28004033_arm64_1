package gj4;

/* loaded from: classes3.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247367d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247368e;

    public e0(m mVar, String str) {
        this.f247368e = mVar;
        this.f247367d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247368e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247367d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onVoiceDownloadProgress fail, ex = %s", e16.getMessage());
        }
    }
}
