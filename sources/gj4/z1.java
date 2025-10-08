package gj4;

/* loaded from: classes3.dex */
public class z1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f247569d;

    /* renamed from: e */
    public final /* synthetic */ m f247570e;

    public z1(m mVar, String str) {
        this.f247570e = mVar;
        this.f247569d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247570e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247569d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onEmojiStoreGetSearchData fail, ex = %s", e16.getMessage());
        }
    }
}
