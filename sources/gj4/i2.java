package gj4;

/* loaded from: classes3.dex */
public class i2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247394d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247395e;

    public i2(m mVar, String str) {
        this.f247395e = mVar;
        this.f247394d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247395e.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f247394d + ")", null);
        } catch (Exception unused) {
        }
    }
}
