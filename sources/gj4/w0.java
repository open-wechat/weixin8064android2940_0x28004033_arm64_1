package gj4;

/* loaded from: classes3.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247543e;

    public w0(m mVar, String str) {
        this.f247543e = mVar;
        this.f247542d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247543e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247542d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onGetMatchContactList fail, ex = %s", e16.getMessage());
        }
    }
}
