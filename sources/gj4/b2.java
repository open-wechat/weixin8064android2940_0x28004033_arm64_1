package gj4;

/* loaded from: classes3.dex */
public class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247345d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247346e;

    public b2(m mVar, String str) {
        this.f247346e = mVar;
        this.f247345d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247346e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247345d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onGetMsgProofItems fail, ex = %s", e16.getMessage());
        }
    }
}
