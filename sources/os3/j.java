package os3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.core.d3;
import com.tencent.mm.plugin.webview.core.q0;
import yb0.m2;

/* loaded from: classes6.dex */
public final class j extends d3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m2 f322146b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f322147c;

    public j(m2 m2Var, Context context) {
        this.f322146b = m2Var;
        this.f322147c = context;
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void e() {
        m2 m2Var = this.f322146b;
        SnsMethodCalculate.markStartTimeMs("onBinded", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$create$2$1$1");
        try {
            ((q0) m2Var).e0().Re(new v(m2Var, this.f322147c), ((q0) m2Var).V());
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.WebView", "bind web view callback failed", null);
        }
        SnsMethodCalculate.markEndTimeMs("onBinded", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$create$2$1$1");
    }
}
