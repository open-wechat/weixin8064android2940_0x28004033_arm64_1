package com.tencent.mm.plugin.webview.core;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import wq4.tl4;
import wq4.ul4;

/* loaded from: classes6.dex */
public final class s2 implements kj4.a {

    /* renamed from: a */
    public boolean f171943a;

    /* renamed from: c */
    public Point f171945c;

    /* renamed from: d */
    public long f171946d;

    /* renamed from: f */
    public final /* synthetic */ yb0.g2 f171948f;

    /* renamed from: g */
    public final /* synthetic */ c3 f171949g;

    /* renamed from: b */
    public String f171944b = "";

    /* renamed from: e */
    public final com.tencent.mm.plugin.webview.model.b3 f171947e = new com.tencent.mm.plugin.webview.model.b3();

    public s2(yb0.g2 g2Var, c3 c3Var) {
        this.f171948f = g2Var;
        this.f171949g = c3Var;
    }

    @Override // kj4.a
    public boolean a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return !this.f171948f.f433526g && c(url);
    }

    public final boolean b(String url, int i16) {
        kotlin.jvm.internal.o.g(url, "url");
        c3 c3Var = this.f171949g;
        String stringExtra = c3Var.d0().getStringExtra("geta8key_username");
        int iK0 = c3Var.k0(stringExtra);
        if (!this.f171943a) {
            this.f171944b = url;
        }
        ij4.b bVar = c3Var.f171902l;
        if (bVar.f270534b && bVar.f270546n && !bVar.f270536d && ((Boolean) ((oh5.n) u3.f171972g).getValue()).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.s(c3Var.o1(), "handle oauth fail on background", null);
            c3Var.K(c3Var.f171909o0, url);
            return false;
        }
        com.tencent.mm.plugin.webview.model.h2 h2Var = c3Var.f171766o1;
        n2 n2Var = (n2) h2Var;
        n2Var.getClass();
        com.tencent.mm.plugin.webview.model.b3 oauthMultiAccountMgr = this.f171947e;
        kotlin.jvm.internal.o.g(oauthMultiAccountMgr, "oauthMultiAccountMgr");
        com.tencent.mm.plugin.webview.model.b3 b3Var = n2Var.f171866c;
        if (b3Var != null) {
            b3Var.c();
        }
        n2Var.f171866c = oauthMultiAccountMgr;
        com.tencent.mm.plugin.webview.stub.v0 v0VarE0 = c3Var.e0();
        m2 m2Var = c3Var.f171767p1;
        int iE = c3Var.j1().e();
        Context contextZ = c3Var.Z();
        Dialog dialog = c3Var.f171908o;
        com.tencent.mm.plugin.webview.model.g2.f172853a = System.currentTimeMillis();
        vk4.b.INSTANCE.c(1, "");
        n2 n2Var2 = (n2) h2Var;
        String strC = n2Var2.c();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "doOauthAuthorize scene: %d, autoOauth: %d, url=%s", Integer.valueOf(iK0), Integer.valueOf(i16), strC);
        com.tencent.mm.plugin.webview.model.s1 s1Var = new com.tencent.mm.plugin.webview.model.s1(n2Var2);
        c3 c3Var2 = (c3) n2Var2.f171864a.get();
        if (c3Var2 != null) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = n2Var2.f171865b;
            if (r3Var != null && r3Var.isShowing()) {
                r3Var.dismiss();
            }
            if (r3Var != null) {
                r3Var.setCancelMessage(null);
            }
            if (r3Var != null) {
                r3Var.setDismissMessage(null);
            }
            n2Var2.f171865b = tw4.e1.P(c3Var2.f171880a.getActivityContextIfHas(), null, c3Var2.Z().getString(R.string.gga), true, true, s1Var);
        }
        tl4 tl4Var = new tl4();
        tl4Var.f410858d = url;
        tl4Var.f410859e = stringExtra;
        tl4Var.f410860f = iK0;
        tl4Var.f410861g = i16;
        tl4Var.f410863i = strC;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = tl4Var;
        lVar.f66575b = new ul4();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/oauth_authorize";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.pay.x0.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        WeakReference weakReference = new WeakReference(contextZ);
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new com.tencent.mm.plugin.webview.model.t1(weakReference, v0VarE0, n2Var2, m2Var, url, iE, dialog));
        return true;
    }

    public final boolean c(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (6 == this.f171949g.d0().getIntExtra("geta8key_scene", 0)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "shouldNativeOauthIntercept from oauth", null);
            return false;
        }
        if (x8.K0(url)) {
            return false;
        }
        if (com.tencent.mm.plugin.webview.model.i2.f172912a == null && !com.tencent.mm.plugin.webview.model.i2.f172913b) {
            String strB = com.tencent.mm.plugin.webview.model.i2.b();
            if (x8.K0(strB)) {
                strB = w9.a(R.string.fya) + "/connect/oauth2/authorize";
            }
            com.tencent.mm.plugin.webview.model.i2.f172912a = strB.split(";");
            com.tencent.mm.plugin.webview.model.i2.f172913b = true;
        }
        String[] strArr = com.tencent.mm.plugin.webview.model.i2.f172912a;
        if (strArr == null || strArr.length == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "isOauthHost sOauthHostPaths nil", null);
            return false;
        }
        Uri uri = Uri.parse(url);
        String str = uri.getAuthority() + uri.getPath();
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "isOauthHost target nil", null);
            return false;
        }
        int i16 = 0;
        while (true) {
            String[] strArr2 = com.tencent.mm.plugin.webview.model.i2.f172912a;
            if (i16 >= strArr2.length) {
                return false;
            }
            if (str.equalsIgnoreCase(strArr2[i16])) {
                return true;
            }
            i16++;
        }
    }

    @Override // kj4.a
    public boolean e(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return b(url, (this.f171943a || !((n2) this.f171949g.f171766o1).e()) ? 0 : 1);
    }
}
