package gj4;

/* loaded from: classes3.dex */
public class x1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247550e;

    public x1(m mVar, String str) {
        this.f247550e = mVar;
        this.f247549d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f247550e.f247423a.evaluateJavascript(this.f247549d, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onPullDownRefresh fail, ex = %s", e16.getMessage());
        }
    }
}
