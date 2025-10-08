package gj4;

/* loaded from: classes3.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247565d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247566e;

    public z(m mVar, String str) {
        this.f247566e = mVar;
        this.f247565d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247566e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247565d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onVoiceRecordEnd fail, ex = %s", e16.getMessage());
        }
    }
}
