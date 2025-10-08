package pk4;

import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes6.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f328080d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f328081e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f328082f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r3 f328083g;

    public y(d0 d0Var, WebViewUI webViewUI, boolean z16, r3 r3Var) {
        this.f328080d = d0Var;
        this.f328081e = webViewUI;
        this.f328082f = z16;
        this.f328083g = r3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("WebviewScreenShotHelper", "captureResult failed: permission denied", null);
        d0.c(this.f328080d, this.f328081e, this.f328082f, this.f328083g);
    }
}
