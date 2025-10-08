package pr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.ui.tools.widget.n4;
import com.tencent.mm.plugin.webview.ui.tools.widget.y1;

/* loaded from: classes4.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f330264d;

    public h(i iVar) {
        this.f330264d = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper$releaseWebView$1");
        SnsMethodCalculate.markStartTimeMs("access$getWebViewController$p", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
        y1 y1Var = this.f330264d.f330273s;
        SnsMethodCalculate.markEndTimeMs("access$getWebViewController$p", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
        if (y1Var != null) {
            ((n4) y1Var).r();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper$releaseWebView$1");
    }
}
