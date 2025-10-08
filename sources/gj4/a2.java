package gj4;

/* loaded from: classes3.dex */
public class a2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247338d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247339e;

    public a2(m mVar, String str) {
        this.f247339e = mVar;
        this.f247338d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247339e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247338d + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onEmojiStoreGetSearchData fail, ex = %s", e16.getMessage());
        }
    }
}
