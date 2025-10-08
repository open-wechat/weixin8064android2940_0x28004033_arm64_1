package gj4;

/* loaded from: classes3.dex */
public class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247555d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247556e;

    public y1(m mVar, String str) {
        this.f247556e = mVar;
        this.f247555d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247556e.f247423a.evaluateJavascript(this.f247555d, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onPullDownRefresh fail, ex = %s", e16.getMessage());
        }
    }
}
