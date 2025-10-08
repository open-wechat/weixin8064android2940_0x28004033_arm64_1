package qs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.Map;
import pw3.l0;

/* loaded from: classes4.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public static final e0 f339547a = new e0();

    public final void a(MMWebView webView, Map map) {
        SnsMethodCalculate.markStartTimeMs("setWebViewInputKeyboard", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghIdUtil");
        kotlin.jvm.internal.o.g(webView, "webView");
        SnsMethodCalculate.markStartTimeMs("supportSettingWebViewInput", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
        int iL0 = l0.l0(iw1.c0.clicfg_sns_ad_vangogh_webview_keyboard, 0);
        m2.j("SnsAd.DynamicCanvas", "setting webview input method value is " + iL0, null);
        boolean z16 = iL0 > 0;
        SnsMethodCalculate.markEndTimeMs("supportSettingWebViewInput", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
        if (z16) {
            Object obj = map != null ? map.get("settingWebViewKeyboard") : null;
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            webView.setInputOutOfKeyboardEnable(bool != null ? bool.booleanValue() : false);
        }
        SnsMethodCalculate.markEndTimeMs("setWebViewInputKeyboard", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghIdUtil");
    }
}
