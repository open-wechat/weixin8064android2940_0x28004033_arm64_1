package gj4;

/* loaded from: classes3.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247358d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247359e;

    public d0(m mVar, String str) {
        this.f247359e = mVar;
        this.f247358d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247359e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247358d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onVoiceUploadProgress fail, ex = %s", e16.getMessage());
        }
    }
}
