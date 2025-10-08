package gj4;

/* loaded from: classes3.dex */
public class d2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247362d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247363e;

    public d2(m mVar, String str) {
        this.f247363e = mVar;
        this.f247362d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247363e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247362d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onGetMsgProofItems fail, ex = %s", e16.getMessage());
        }
    }
}
