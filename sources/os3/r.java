package os3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.ui.tools.widget.f7;

/* loaded from: classes4.dex */
public final /* synthetic */ class r implements f7, kotlin.jvm.internal.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f322161a;

    public r(di5.l function) {
        kotlin.jvm.internal.o.g(function, "function");
        this.f322161a = function;
    }

    @Override // kotlin.jvm.internal.j
    public final oh5.b b() {
        SnsMethodCalculate.markStartTimeMs("getFunctionDelegate", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$sam$com_tencent_mm_plugin_webview_ui_tools_widget_WebViewChromeClientCreator$0");
        SnsMethodCalculate.markEndTimeMs("getFunctionDelegate", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$sam$com_tencent_mm_plugin_webview_ui_tools_widget_WebViewChromeClientCreator$0");
        return this.f322161a;
    }

    public final boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$sam$com_tencent_mm_plugin_webview_ui_tools_widget_WebViewChromeClientCreator$0");
        boolean zB = false;
        if ((obj instanceof f7) && (obj instanceof kotlin.jvm.internal.j)) {
            zB = kotlin.jvm.internal.o.b(b(), ((kotlin.jvm.internal.j) obj).b());
        }
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$sam$com_tencent_mm_plugin_webview_ui_tools_widget_WebViewChromeClientCreator$0");
        return zB;
    }

    public final int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$sam$com_tencent_mm_plugin_webview_ui_tools_widget_WebViewChromeClientCreator$0");
        int iHashCode = b().hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory$sam$com_tencent_mm_plugin_webview_ui_tools_widget_WebViewChromeClientCreator$0");
        return iHashCode;
    }
}
