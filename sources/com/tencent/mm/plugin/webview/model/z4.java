package com.tencent.mm.plugin.webview.model;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mars.cdn.CdnLogic;
import java.util.ArrayList;
import vj.w6;

/* loaded from: classes6.dex */
public final class z4 extends com.tencent.mm.plugin.webview.core.g3 {

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f173170c;

    /* renamed from: d, reason: collision with root package name */
    public static final ArrayList f173171d;

    /* renamed from: b, reason: collision with root package name */
    public boolean f173172b;

    static {
        y4 y4Var = new y4(null);
        ArrayList arrayListD = ph5.c0.d("weixin.qq.com", "tenpay.com", "pay.weixin.qq.com", "payapp.weixin.qq.com", "wx.tenpay.com", "support.weixin.qq.com", "action.weixin.qq.com", "log.weixin.qq.com", "api.mch.weixin.qq.com", "act.weixin.qq.com", "res.wx.qq.com", "res2.wx.qq.com", "pingjs.qq.com", "badjs.weixinbridge.com", "mmbiz.qpic.cn", "wx.qlogo.cn", "wx.gtimg.com", "weixin110.qq.com", "security.wechat.com", "shminorshort.weixin.qq.com", "kf.qq.com", "act.wechatpay.cn", "gtimg.wechatpay.cn", "tenpay.wechatpay.cn", "reswx.wechatpay.cn", "pay.wechatpay.cn", "payapp.wechatpay.cn", "reswx2.wechatpay.cn", "support.wechat.com");
        f173170c = arrayListD;
        ArrayList arrayListD2 = ph5.c0.d("game.weixin.qq.com");
        f173171d = arrayListD2;
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_teen_mode_h5_domain_allow_list_1_v2, "", true);
        kotlin.jvm.internal.o.d(strFa);
        y4.a(y4Var, strFa);
        String strFa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_teen_mode_h5_domain_allow_list_2_v2, "", true);
        kotlin.jvm.internal.o.d(strFa2);
        y4.a(y4Var, strFa2);
        String strFa3 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_teen_mode_h5_domain_block_list_1_v2, "", true);
        kotlin.jvm.internal.o.d(strFa3);
        y4.b(y4Var, strFa3);
        String strFa4 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_teen_mode_h5_domain_block_list_2_v2, "", true);
        kotlin.jvm.internal.o.d(strFa4);
        y4.b(y4Var, strFa4);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewTeenModeInterceptor", "initWebViewTeenModeInterceptor blockList size: %d, %s, allowList size: %d, %s", Integer.valueOf(arrayListD2.size()), arrayListD2, Integer.valueOf(arrayListD.size()), arrayListD);
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean i() {
        w6 w6Var = (w6) rg0.j1.s(w6.class);
        boolean z16 = false;
        if (!(w6Var != null ? w6Var.isTeenMode() : false)) {
            return true;
        }
        String str = c().f171906n;
        if (str == null || wk5.n0.K(str)) {
            return true;
        }
        sj1.u uVar = (sj1.u) rg0.j1.s(sj1.u.class);
        if (uVar != null && ((rj1.f0) uVar).n(str)) {
            z16 = true;
        }
        int i16 = z16 ? 2 : 3;
        String strC = vk4.c.f383985a.c(str);
        boolean zV = v(i16, strC);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewTeenModeInterceptor", "onTeenModeStatusChange bizType=" + i16 + ", bizKey = " + strC + " hasAuthorized=" + this.f173172b + ", newHasAuthorized=" + zV + ", url=" + str, null);
        if (zV && !this.f173172b) {
            this.f173172b = zV;
            c().f171880a.loadUrl("about:blank");
            c().f171881a0 = true;
            c().V0(str, true, 8);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean p(String url, Intent intent) {
        boolean booleanExtra;
        kotlin.jvm.internal.o.g(url, "url");
        if (intent != null) {
            try {
                booleanExtra = intent.getBooleanExtra("key_enable_teen_mode_check", false);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewTeenModeInterceptor", e16, "overrideStartLoadBefore get enableTeenModeCheck exception", new Object[0]);
                y(true, null);
            }
        } else {
            booleanExtra = false;
        }
        if (!booleanExtra) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewTeenModeInterceptor", "overrideStartLoadBefore not enableTeenModeCheck", null);
            y(true, null);
            return false;
        }
        boolean zIsTeenMode = ((w6) rg0.j1.s(w6.class)).isTeenMode();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewTeenModeInterceptor", "overrideStartLoadBefore url: %s, isTeenMode: %s", url, Boolean.valueOf(zIsTeenMode));
        if (!zIsTeenMode) {
            y(true, null);
            return false;
        }
        String host = Uri.parse(url).getHost();
        if (host == null || host.length() == 0) {
            y(true, null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewTeenModeInterceptor", "overrideStartLoadBefore host: %s, allow: %b, block: %b", host, Boolean.valueOf(w(host)), Boolean.valueOf(x(host)));
        if (w(host) && !x(host)) {
            y(true, null);
            return false;
        }
        boolean zV = v(3, vk4.c.f383985a.c(url));
        this.f173172b = zV;
        if (zV) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewTeenModeInterceptor", "overrideStartLoadBefore hasAuthorized", null);
            return false;
        }
        y(zV, url);
        com.tencent.mm.plugin.webview.core.q0 q0VarC = c();
        String strC9 = ((w6) rg0.j1.s(w6.class)).c9();
        kotlin.jvm.internal.o.f(strC9, "getWebViewTeenModeNoAccessUrl(...)");
        com.tencent.mm.plugin.webview.core.q0.W0(q0VarC, strC9, true, 0, 4, null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    @Override // com.tencent.mm.plugin.webview.core.g3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean s(int r1, boolean r2, java.lang.String r3, java.lang.String r4) {
        /*
            r0 = this;
            java.lang.String r1 = "reqUrl"
            kotlin.jvm.internal.o.g(r3, r1)
            java.lang.String r1 = "fullUrl"
            kotlin.jvm.internal.o.g(r4, r1)
            java.lang.Class<vj.w6> r1 = vj.w6.class
            wg0.a r1 = rg0.j1.s(r1)
            vj.w6 r1 = (vj.w6) r1
            r2 = 0
            if (r1 == 0) goto L1b
            boolean r1 = r1.isTeenMode()
            goto L1c
        L1b:
            r1 = r2
        L1c:
            if (r1 == 0) goto L6b
            java.lang.Class<sj1.u> r1 = sj1.u.class
            wg0.a r1 = rg0.j1.s(r1)
            sj1.u r1 = (sj1.u) r1
            if (r1 == 0) goto L32
            rj1.f0 r1 = (rj1.f0) r1
            boolean r1 = r1.n(r4)
            r3 = 1
            if (r1 != r3) goto L32
            goto L33
        L32:
            r3 = r2
        L33:
            if (r3 == 0) goto L6b
            vk4.c r1 = vk4.c.f383985a
            java.lang.String r1 = r1.c(r4)
            r3 = 2
            boolean r1 = r0.v(r3, r1)
            r0.f173172b = r1
            r0.y(r1, r4)
            com.tencent.mm.plugin.webview.core.q0 r1 = r0.c()
            java.util.Map r1 = r1.R
            boolean r3 = r0.f173172b
            if (r3 == 0) goto L53
            java.lang.String r3 = "true"
            goto L55
        L53:
            java.lang.String r3 = "false"
        L55:
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.String r4 = "teenModeTemporaryAuthorized"
            r1.put(r4, r3)
            com.tencent.mm.plugin.webview.core.q0 r1 = r0.c()
            java.util.Map r1 = r1.R
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.Object r1 = r1.get(r4)
            java.lang.String r1 = (java.lang.String) r1
        L6b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.model.z4.s(int, boolean, java.lang.String, java.lang.String):boolean");
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean t() {
        i();
        return false;
    }

    public final boolean v(int i16, String bizKey) {
        kotlin.jvm.internal.o.g(bizKey, "bizKey");
        try {
            com.tencent.mm.plugin.webview.stub.v0 v0VarE0 = c().e0();
            Bundle bundle = new Bundle();
            bundle.putInt("bizType", i16);
            bundle.putString("bizKey", bizKey);
            Bundle bundleF1 = v0VarE0.f1(CdnLogic.kAppTypeFestivalImage, bundle);
            kotlin.jvm.internal.o.e(bundleF1, "null cannot be cast to non-null type android.os.Bundle");
            boolean z16 = bundleF1.getBoolean("authorized", false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewTeenModeInterceptor", "hasAuthorization:bizType=" + i16 + ", bizKey = " + bizKey + ", authorized = " + z16, null);
            return z16;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewTeenModeInterceptor", "get hasAuthorization error " + th6.getMessage(), null);
            return false;
        }
    }

    public final boolean w(String str) {
        for (String str2 : f173170c) {
            if (kotlin.jvm.internal.o.b(str, str2)) {
                return true;
            }
            if (wk5.i0.l(str, "." + str2, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean x(String str) {
        for (String str2 : f173171d) {
            if (kotlin.jvm.internal.o.b(str, str2)) {
                return true;
            }
            if (wk5.i0.l(str, "." + str2, false)) {
                return true;
            }
        }
        return false;
    }

    public final void y(boolean z16, String str) {
        this.f173172b = z16;
        c().f171904m = !z16;
        c().f171906n = str;
    }
}
