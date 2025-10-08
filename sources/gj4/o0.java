package gj4;

/* loaded from: classes3.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247479d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247480e;

    public o0(m mVar, String str) {
        this.f247480e = mVar;
        this.f247479d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247480e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247479d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onGetSmiley fail, ex = %s", e16.getMessage());
        }
    }
}
