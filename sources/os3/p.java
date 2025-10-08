package os3;

import android.content.Context;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.f0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.plugin.webview.ui.tools.widget.n4;
import com.tencent.mm.plugin.webview.ui.tools.widget.y1;
import y45.f2;

/* loaded from: classes4.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f322159d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context) {
        super(1);
        this.f322159d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        f fVar;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$createWebViewWithController$customWebChromeClientCreator$1");
        y1 webViewWithController = (y1) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$createWebViewWithController$customWebChromeClientCreator$1");
        kotlin.jvm.internal.o.g(webViewWithController, "webViewWithController");
        q0 q0Var = ((n4) webViewWithController).G;
        if (q0Var != null) {
            fVar = new f(this.f322159d, q0Var.Q, new f0(), q0Var);
        } else {
            fVar = null;
        }
        f2 f2Var = new f2(fVar);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$createWebViewWithController$customWebChromeClientCreator$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$createWebViewWithController$customWebChromeClientCreator$1");
        return f2Var;
    }
}
