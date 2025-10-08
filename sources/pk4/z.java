package pk4;

import bv4.n0;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import oh5.f0;

/* loaded from: classes6.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f328084d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f328085e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f328086f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r3 f328087g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f328088h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f328089i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d0 f328090m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(WebViewUI webViewUI, d0 d0Var, boolean z16, r3 r3Var, di5.l lVar, boolean z17, d0 d0Var2) {
        super(1);
        this.f328084d = webViewUI;
        this.f328085e = d0Var;
        this.f328086f = z16;
        this.f328087g = r3Var;
        this.f328088h = lVar;
        this.f328089i = z17;
        this.f328090m = d0Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g eVar = (g) obj;
        if (eVar instanceof f) {
            StringBuilder sb6 = new StringBuilder("captureResult sucess: h:");
            f fVar = (f) eVar;
            sb6.append(fVar.f328014c);
            sb6.append(" w:");
            sb6.append(fVar.f328013b);
            m2.j("WebviewScreenShotHelper", sb6.toString(), null);
            n70.b0 b0Var = (n70.b0) n0.c(n70.b0.class);
            WebViewUI webViewUI = this.f328084d;
            d0 d0Var = this.f328085e;
            boolean z16 = this.f328089i;
            boolean z17 = this.f328086f;
            r3 r3Var = this.f328087g;
            ((m70.g) b0Var).ma(webViewUI, new x(d0Var, z16, webViewUI, z17, r3Var, this.f328090m, eVar), new y(d0Var, webViewUI, z17, r3Var));
        } else {
            m2.j("WebviewScreenShotHelper", "captureResult failed: capture failed", null);
            d0.c(this.f328085e, this.f328084d, this.f328086f, this.f328087g);
        }
        di5.l lVar = this.f328088h;
        if (lVar != null) {
            if (eVar == null) {
                eVar = new e(null, 1, null);
            }
            lVar.invoke(eVar);
        }
        return f0.f319900a;
    }
}
