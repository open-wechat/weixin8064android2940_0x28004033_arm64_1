package os3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.ui.tools.widget.n4;
import com.tencent.mm.plugin.webview.ui.tools.widget.y1;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f322160d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(View view) {
        super(0);
        this.f322160d = view;
    }

    @Override // di5.a
    public Object invoke() {
        Object tag;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$releaseWebView$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$releaseWebView$1$1");
        View view = this.f322160d;
        if (view != null) {
            SnsMethodCalculate.markStartTimeMs("access$getVIEW_TAG_KEY$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory");
            SnsMethodCalculate.markEndTimeMs("access$getVIEW_TAG_KEY$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory");
            tag = view.getTag(R.id.lpk);
        } else {
            tag = null;
        }
        y1 y1Var = tag instanceof y1 ? (y1) tag : null;
        if (y1Var != null) {
            m2.j("SnsAd.WebView", "IMMWebViewWithController destroy", null);
            ((n4) y1Var).r();
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$releaseWebView$1$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$releaseWebView$1$1");
        return f0Var;
    }
}
