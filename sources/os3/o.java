package os3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.plugin.webview.ui.tools.WebViewKeyboardLinearLayout;
import com.tencent.mm.plugin.webview.ui.tools.widget.n4;
import com.tencent.mm.plugin.webview.ui.tools.widget.y1;

/* loaded from: classes4.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f322156d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f322157e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f322158f;

    public o(y1 y1Var, g gVar, Context context) {
        this.f322156d = y1Var;
        this.f322157e = gVar;
        this.f322158f = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$createWebViewWithController$3");
        y1 y1Var = this.f322156d;
        n4 n4Var = (n4) y1Var;
        q0 q0Var = n4Var.G;
        g gVar = this.f322157e;
        if (q0Var != null) {
            q0Var.E(new n(q0Var, this.f322158f));
            q0Var.D(gVar);
        }
        n4Var.f().setWebViewCallbackClient(gVar);
        WebViewKeyboardLinearLayout webViewKeyboardLinearLayout = n4Var.f177285i;
        if (webViewKeyboardLinearLayout != null) {
            SnsMethodCalculate.markStartTimeMs("access$getVIEW_TAG_KEY$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory");
            SnsMethodCalculate.markEndTimeMs("access$getVIEW_TAG_KEY$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory");
            webViewKeyboardLinearLayout.setTag(R.id.lpk, y1Var);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$createWebViewWithController$3");
    }
}
