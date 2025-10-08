package os3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.plugin.webview.ui.tools.widget.n4;
import com.tencent.mm.plugin.webview.ui.tools.widget.y1;

/* loaded from: classes4.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y1 f322150d;

    /* renamed from: e */
    public final /* synthetic */ a f322151e;

    /* renamed from: f */
    public final /* synthetic */ Context f322152f;

    public l(y1 y1Var, a aVar, Context context) {
        this.f322150d = y1Var;
        this.f322151e = aVar;
        this.f322152f = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$create$5");
        y1 y1Var = this.f322150d;
        q0 q0Var = ((n4) y1Var).G;
        a aVar = this.f322151e;
        if (q0Var != null) {
            q0Var.E(new k(q0Var, this.f322152f));
            q0Var.D(aVar);
        }
        ((n4) y1Var).f().setWebViewCallbackClient(aVar);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$create$5");
    }
}
