package gj4;

/* loaded from: classes3.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247473d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247474e;

    public n1(m mVar, String str) {
        this.f247474e = mVar;
        this.f247473d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247474e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247473d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSearchInputConfirm fail, ex = %s", e16.getMessage());
        }
    }
}
