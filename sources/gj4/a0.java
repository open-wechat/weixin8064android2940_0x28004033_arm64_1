package gj4;

/* loaded from: classes3.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247334d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247335e;

    public a0(m mVar, String str) {
        this.f247335e = mVar;
        this.f247334d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247335e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247334d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onMediaFileUploadProgress fail, ex = %s", e16.getMessage());
        }
    }
}
