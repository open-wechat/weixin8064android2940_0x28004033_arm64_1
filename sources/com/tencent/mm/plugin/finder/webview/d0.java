package com.tencent.mm.plugin.finder.webview;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.am;

/* loaded from: classes6.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f128658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderWebViewHelper f128659e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f128660f;

    public d0(String str, FinderWebViewHelper finderWebViewHelper, boolean z16) {
        this.f128658d = str;
        this.f128659e = finderWebViewHelper;
        this.f128660f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        am amVar;
        String str = this.f128658d;
        boolean zK0 = x8.K0(str);
        FinderWebViewHelper finderWebViewHelper = this.f128659e;
        if (zK0 && ((amVar = finderWebViewHelper.homeContext) == null || (str = amVar.f394892f) == null)) {
            str = "";
        }
        m2.j("Finder.AdWebViewImpl", "startLoadUrl " + str, null);
        finderWebViewHelper.mCurrentURL = str;
        if (this.f128660f) {
            yb0.m2 m2Var = finderWebViewHelper.webViewController;
            if (m2Var != null) {
                ((com.tencent.mm.plugin.webview.core.q0) m2Var).K0();
                return;
            }
            return;
        }
        yb0.m2 m2Var2 = finderWebViewHelper.webViewController;
        if (m2Var2 != null) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            intent.putExtra("useJs", true);
            intent.putExtra("startTime", System.currentTimeMillis());
            String str2 = finderWebViewHelper.transitCommonUxInfo;
            intent.putExtra("common_ux_info_for_jsapi_pay", str2 != null ? str2 : "");
            m2Var2.j(intent);
        }
        he3.a.b("FinderWebViewController-start, commonUxInfo=%s", finderWebViewHelper.transitCommonUxInfo);
    }
}
