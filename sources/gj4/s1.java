package gj4;

/* loaded from: classes3.dex */
public class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247509d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247510e;

    public s1(m mVar, String str) {
        this.f247510e = mVar;
        this.f247509d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247510e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247509d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSearchGuideDataReady fail, ex = %s", e16.getMessage());
        }
    }
}
