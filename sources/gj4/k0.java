package gj4;

/* loaded from: classes3.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247410d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247411e;

    public k0(m mVar, String str) {
        this.f247411e = mVar;
        this.f247410d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247411e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247410d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onNfcTouch fail, ex = %s", e16.getMessage());
        }
    }
}
