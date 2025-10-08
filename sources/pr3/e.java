package pr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.ui.tools.widget.n4;
import com.tencent.mm.plugin.webview.ui.tools.widget.y1;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes4.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f330247d;

    public e(i iVar) {
        this.f330247d = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper$createHalfScreen$1");
        SnsMethodCalculate.markStartTimeMs("access$getWebViewController$p", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
        i iVar = this.f330247d;
        y1 y1Var = iVar.f330273s;
        SnsMethodCalculate.markEndTimeMs("access$getWebViewController$p", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
        MMWebView mMWebViewF = y1Var != null ? ((n4) y1Var).f() : null;
        if (mMWebViewF != null) {
            bv3.y0.b(iVar.e(), mMWebViewF, 0);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper$createHalfScreen$1");
    }
}
