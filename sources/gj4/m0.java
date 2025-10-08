package gj4;

/* loaded from: classes3.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247461d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247462e;

    public m0(m mVar, String str) {
        this.f247462e = mVar;
        this.f247461d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247462e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247461d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onGetKeyboardHeight fail, ex = %s", e16.getMessage());
        }
    }
}
