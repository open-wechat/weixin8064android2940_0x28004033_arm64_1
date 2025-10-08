package com.tencent.mm.plugin.webview.core;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class x1 implements kj4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c3 f171983a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMWebView f171984b;

    public x1(c3 c3Var, MMWebView mMWebView) {
        this.f171983a = c3Var;
        this.f171984b = mMWebView;
    }

    @Override // kj4.a
    public boolean a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (x8.K0(url)) {
            return false;
        }
        m6 m6Var = z8.f181549a;
        return ue.a0.d(url, "weixin://");
    }

    @Override // kj4.a
    public boolean e(String urlOrig) {
        kotlin.jvm.internal.o.g(urlOrig, "urlOrig");
        c3 c3Var = this.f171983a;
        String stringExtra = c3Var.d0().getStringExtra("sentUsername");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        boolean z16 = x8.f182599a;
        int iK0 = c3Var.k0(stringExtra);
        String strV = qo4.x.v(urlOrig);
        if (!qo4.x.q(strV, c3Var.H1)) {
            return false;
        }
        try {
            if (kotlin.jvm.internal.o.b("weixin://dl/shopping", strV)) {
                String strN2 = c3Var.e0().N2();
                kotlin.jvm.internal.o.f(strN2, "getJDUrl(...)");
                if (!x8.K0(strN2)) {
                    yb0.m2.k(this.f171983a, strN2, null, false, 6, null);
                }
            } else if (kotlin.jvm.internal.o.b("weixin://dl/faq", strV)) {
                String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.iz_, Integer.valueOf(c3Var.e0().f3()), Integer.valueOf(c3Var.e0().Mb()));
                kotlin.jvm.internal.o.f(string, "getString(...)");
                yb0.m2.k(this.f171983a, string, null, false, 6, null);
            } else if (kotlin.jvm.internal.o.b("weixin://dl/posts", strV)) {
                c3Var.e0().hh();
            } else if (kotlin.jvm.internal.o.b("weixin://dl/moments", strV)) {
                c3Var.e0().F2();
            } else {
                kotlin.jvm.internal.o.d(strV);
                if (wk5.i0.w(strV, "weixin://dl/feedback", false)) {
                    kotlin.jvm.internal.o.f(c3Var.e0().jd(strV), "getFeedbackUrl(...)");
                } else if (kotlin.jvm.internal.o.b("weixin://dl/scan", strV)) {
                    Intent intent = new Intent();
                    intent.putExtra("key_scan_report_enter_scene", 27);
                    oq4.l.k(c3Var.Z(), "scanner", ".ui.BaseScanUI", intent, false);
                } else {
                    qo4.x.m(this.f171984b.getActivityContextIfHas(), strV);
                }
            }
            ArrayList arrayList = new ArrayList();
            kotlin.jvm.internal.o.d(strV);
            arrayList.add(strV);
            arrayList.add("1");
            arrayList.add(String.valueOf(iK0));
            String stringExtra2 = c3Var.d0().getStringExtra("sentUsername");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            arrayList.add(stringExtra2);
            String strI = c3Var.i();
            if (strI != null) {
                str = strI;
            }
            arrayList.add(str);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.l(11405, arrayList);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(c3Var.o1(), "kv report fail, ex = %s", e16.getMessage());
        }
        return true;
    }
}
