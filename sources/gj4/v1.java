package gj4;

/* loaded from: classes3.dex */
public class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247529d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f247530e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f247531f;

    public v1(m mVar, String str, String str2) {
        this.f247531f = mVar;
        this.f247529d = str;
        this.f247530e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247531f.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247529d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "%s fail, ex = %s", this.f247530e, e16.getMessage());
        }
    }
}
