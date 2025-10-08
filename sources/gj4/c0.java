package gj4;

/* loaded from: classes3.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247349d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247350e;

    public c0(m mVar, String str) {
        this.f247350e = mVar;
        this.f247349d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247350e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247349d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onImageDownloadProgress fail, ex = %s", e16.getMessage());
        }
    }
}
