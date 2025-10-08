package pk4;

import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import oh5.f0;

/* loaded from: classes6.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f328056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f328057e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f328058f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r3 f328059g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(d0 d0Var, WebViewUI webViewUI, boolean z16, r3 r3Var) {
        super(0);
        this.f328056d = d0Var;
        this.f328057e = webViewUI;
        this.f328058f = z16;
        this.f328059g = r3Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("WebviewScreenShotHelper", "captureResult failed: save failed", null);
        d0.c(this.f328056d, this.f328057e, this.f328058f, this.f328059g);
        return f0.f319900a;
    }
}
