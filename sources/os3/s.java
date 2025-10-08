package os3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import kotlin.Result;
import kotlin.ResultKt;
import oh5.f0;
import pw3.x0;
import wk5.n0;

/* loaded from: classes4.dex */
public final class s {

    /* renamed from: a */
    public static final s f322162a = new s();

    public final String a(String str, qs3.l lVar) {
        String strB;
        SnsMethodCalculate.markStartTimeMs("makeUpUrlWithParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory");
        String strA = fs3.h.a(lVar);
        if (!(strA.length() > 0) || n0.A(str, "&uxinfo=", false, 2, null) || (strB = x0.b(str, strA)) == null) {
            strB = str;
        }
        if (!(strB.length() == 0)) {
            str = strB;
        }
        SnsMethodCalculate.markEndTimeMs("makeUpUrlWithParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory");
        return str;
    }

    public final void b(MMWebView mMWebView, boolean z16) {
        Object objM311constructorimpl;
        SnsMethodCalculate.markStartTimeMs("setInputOutOfKeyboardEnable", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory");
        if (mMWebView == null) {
            SnsMethodCalculate.markEndTimeMs("setInputOutOfKeyboardEnable", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory");
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            m2.j("SnsAd.WebView", "setInputOutOfKeyboardEnable, settingWebViewKeyboard is " + z16, null);
            mMWebView.setInputOutOfKeyboardEnable(z16);
            objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            pw3.p.c("SnsAd.WebView", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        Result.m317isFailureimpl(objM311constructorimpl);
        SnsMethodCalculate.markEndTimeMs("setInputOutOfKeyboardEnable", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory");
    }
}
