package os3;

import android.content.Context;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.f0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.plugin.webview.ui.tools.widget.n4;
import com.tencent.mm.plugin.webview.ui.tools.widget.y1;
import y45.f2;

/* loaded from: classes4.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ Context f322153d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context) {
        super(1);
        this.f322153d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$create$customWebChromeClientCreator$1");
        y1 webViewWithController = (y1) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$create$customWebChromeClientCreator$1");
        kotlin.jvm.internal.o.g(webViewWithController, "webViewWithController");
        q0 q0Var = ((n4) webViewWithController).G;
        kotlin.jvm.internal.o.d(q0Var);
        f2 f2Var = new f2(new b(this.f322153d, q0Var, new f0()));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$create$customWebChromeClientCreator$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$create$customWebChromeClientCreator$1");
        return f2Var;
    }
}
