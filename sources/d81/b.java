package d81;

/* loaded from: classes6.dex */
public final class b implements com.tencent.mm.plugin.appbrand.jsapi.webview.l {

    /* renamed from: a, reason: collision with root package name */
    public final n f208943a;

    public b(n view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f208943a = view;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.l
    public void H0(String str) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.l
    public void a(String str) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.l
    public int getBinderID() {
        return hashCode();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.l
    public void postMessage(String str) {
        this.f208943a.getJsBridgeComponentDelegate().e("onMiniProgramMessage", str, 0);
    }
}
