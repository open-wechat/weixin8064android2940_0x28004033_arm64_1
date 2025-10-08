package com.tencent.mm.plugin.webview.ui.tools.widget;

import com.tencent.mm.R;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URL;

/* loaded from: classes6.dex */
public final class j4 extends com.tencent.mm.plugin.webview.core.d3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n4 f177187b;

    public j4(n4 n4Var) {
        this.f177187b = n4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.webview.core.d3
    public void a(int i16, String reqUrl) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        n4 n4Var = this.f177187b;
        d0 d0Var = n4Var.f177292s;
        com.tencent.mm.plugin.webview.core.q0 q0Var = n4Var.G;
        d0Var.getClass();
        if (q0Var == null) {
            return;
        }
        com.tencent.mm.plugin.webview.permission.v vVar = q0Var.Q;
        if (vVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.HalfScreenWebViewMenuHelper", "setShareFuncFlag params failed", null);
            return;
        }
        String strA0 = q0Var.a0();
        if (x8.K0(strA0)) {
            return;
        }
        try {
            if (kotlin.jvm.internal.o.b(new URL(strA0).getHost(), w9.a(R.string.fy9))) {
                JsapiPermissionWrapper jsapiPermissionWrapperC = vVar.c();
                kotlin.jvm.internal.o.f(jsapiPermissionWrapperC, "getJsPerm(...)");
                boolean zF = d0Var.f(jsapiPermissionWrapperC, 21, 1);
                int i17 = zF;
                if (d0Var.f(jsapiPermissionWrapperC, 23, 2)) {
                    i17 = (zF ? 1 : 0) | 2;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HalfScreenWebViewMenuHelper", "getShareFuncFlag %d", Integer.valueOf(i17));
                if (q0Var.g0() != null) {
                    q0Var.g0().R("setFuncFlag", i17);
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.HalfScreenWebViewMenuHelper", "create url fail : " + e16.getLocalizedMessage(), null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void e() {
        n4 n4Var = this.f177187b;
        try {
            com.tencent.mm.plugin.webview.core.q0 q0Var = n4Var.G;
            if (q0Var != null) {
                com.tencent.mm.plugin.webview.stub.v0 v0VarE0 = q0Var.e0();
                com.tencent.mm.plugin.webview.core.q0 q0Var2 = n4Var.G;
                v0VarE0.Q4(q0Var2 != null ? q0Var2.V() : 0);
            }
            com.tencent.mm.plugin.webview.core.q0 q0Var3 = n4Var.G;
            if (q0Var3 != null) {
                com.tencent.mm.plugin.webview.stub.v0 v0VarE02 = q0Var3.e0();
                l6 l6VarI = n4Var.i();
                com.tencent.mm.plugin.webview.core.q0 q0Var4 = n4Var.G;
                v0VarE02.Re(l6VarI, q0Var4 != null ? q0Var4.V() : 0);
            }
            com.tencent.mm.plugin.webview.core.q0 q0Var5 = n4Var.G;
            if (q0Var5 != null) {
                q0Var5.s0(n4Var.f177284h);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMWebViewWithController", th6, "initWebViewController exception", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void j() {
        gj4.m mVarG0;
        n4 n4Var = this.f177187b;
        com.tencent.mm.plugin.webview.core.q0 q0Var = n4Var.G;
        if (q0Var == null || (mVarG0 = q0Var.g0()) == null) {
            return;
        }
        mVarG0.y("onCreate", n4Var.f177282f.f177020b);
    }
}
