package com.tencent.mm.plugin.webview.ui.tools;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.webkit.URLUtil;
import android.webkit.WebView;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.MMWebView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class z4 implements wj4.g {

    /* renamed from: r, reason: collision with root package name */
    public static byte[] f177505r;

    /* renamed from: s, reason: collision with root package name */
    public static String f177506s;

    /* renamed from: t, reason: collision with root package name */
    public static boolean f177507t;

    /* renamed from: u, reason: collision with root package name */
    public static final Map f177508u = new HashMap();

    /* renamed from: v, reason: collision with root package name */
    public static final Map f177509v = new HashMap();

    /* renamed from: w, reason: collision with root package name */
    public static long f177510w = 0;

    /* renamed from: x, reason: collision with root package name */
    public static long f177511x = 0;

    /* renamed from: y, reason: collision with root package name */
    public static IListener f177512y;

    /* renamed from: b, reason: collision with root package name */
    public String f177514b;

    /* renamed from: c, reason: collision with root package name */
    public com.tencent.xweb.d1 f177515c;

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.xweb.d1 f177516d;

    /* renamed from: e, reason: collision with root package name */
    public vk4.s f177517e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f177518f;

    /* renamed from: g, reason: collision with root package name */
    public final w80.g2 f177519g;

    /* renamed from: h, reason: collision with root package name */
    public vk4.h0 f177520h;

    /* renamed from: n, reason: collision with root package name */
    public final WeakReference f177526n;

    /* renamed from: o, reason: collision with root package name */
    public wj4.f f177527o;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f177513a = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public String f177521i = "";

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f177522j = new HashMap();

    /* renamed from: k, reason: collision with root package name */
    public Long f177523k = 0L;

    /* renamed from: l, reason: collision with root package name */
    public Long f177524l = 0L;

    /* renamed from: m, reason: collision with root package name */
    public Long f177525m = 0L;

    /* renamed from: p, reason: collision with root package name */
    public final vk4.r f177528p = new i5(this);

    /* renamed from: q, reason: collision with root package name */
    public final com.tencent.mm.ui.widget.snackbar.g f177529q = new h5(this);

    public z4(wj4.f fVar) {
        this.f177526n = new WeakReference(fVar.getContext());
        this.f177527o = fVar;
        w80.n2 n2Var = (w80.n2) bv4.n0.c(w80.n2.class);
        Activity context = fVar.getContext();
        w80.e2 e2Var = new w80.e2() { // from class: com.tencent.mm.plugin.webview.ui.tools.z4$$a
            @Override // w80.e2
            public final void a() {
                z4 z4Var = this.f177530a;
                com.tencent.mm.ui.widget.dialog.i1 i1Var = z4Var.f177518f;
                if (i1Var == null || !i1Var.i()) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.x3.h(new j5(z4Var));
            }
        };
        ((v80.q2) n2Var).getClass();
        this.f177519g = new ScanCodeSheetItemLogic(context, e2Var);
    }

    public static boolean a(z4 z4Var, View view) {
        MMWebView mMWebView;
        com.tencent.xweb.d1 hitTestResult;
        int i16;
        int i17;
        if (z4Var.q() || (mMWebView = z4Var.f177527o.getController().f171880a) == null) {
            return false;
        }
        try {
            if (view instanceof WebView) {
                com.tencent.xweb.d1 hitTestResult2 = mMWebView.getHitTestResult();
                if (hitTestResult2 != null && ((i17 = hitTestResult2.f204228a) == 5 || i17 == 8)) {
                    z4Var.t(hitTestResult2);
                }
            } else if ((view instanceof MMWebView) && (hitTestResult = ((MMWebView) view).getHitTestResult()) != null && ((i16 = hitTestResult.f204228a) == 5 || i16 == 8)) {
                z4Var.s(hitTestResult);
            }
            return false;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewLongClickHelper", "onCreateContextMenu exp %s", e16.getMessage());
            return false;
        }
    }

    public static void b(z4 z4Var, int i16, ImageQBarDataBean imageQBarDataBean) {
        String strB;
        vk4.h0 h0Var = z4Var.f177520h;
        if (h0Var == null) {
            return;
        }
        wj4.f fVar = z4Var.f177527o;
        if (fVar != null) {
            h0Var.f384004b = z4Var.f177521i;
            h0Var.f384006d = fVar.getController().R();
        }
        if (imageQBarDataBean != null) {
            vk4.h0 h0Var2 = z4Var.f177520h;
            h0Var2.f384005c = true;
            h0Var2.f384009g = imageQBarDataBean.f149282e == 22 ? "WX_CODE" : "QR_CODE";
            h0Var2.f384008f = imageQBarDataBean.f149281d;
        }
        if (URLUtil.isDataUrl(z4Var.f177514b)) {
            try {
                strB = rj.r.b(z4Var.f177514b);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewLongClickHelper", "getSHA1 ex %s", e16.getMessage());
                strB = "";
            }
        } else {
            String str = z4Var.f177514b;
            com.tencent.mm.sdk.platformtools.m6 m6Var = com.tencent.mm.pluginsdk.ui.tools.z8.f181549a;
            strB = com.tencent.mm.sdk.platformtools.ba.a(str);
        }
        vk4.h0 h0Var3 = z4Var.f177520h;
        h0Var3.f384010h = strB;
        h0Var3.a(i16);
    }

    public static void c(z4 z4Var, String str, Boolean bool) {
        z4Var.getClass();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewLongClickHelper", "processImgSosoLogic mResultOfImageUrl nil", null);
            return;
        }
        try {
            com.tencent.mm.pluginsdk.ui.tools.z8.f(z4Var.l(), str, z4Var.f177521i, com.tencent.xweb.d.g().a(str), z4Var.k(), new g5(z4Var, bool));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewLongClickHelper", "processImgSosoLogic Exception:%s", e16.getLocalizedMessage());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "processImgSosoLogic", null);
    }

    public static void d(z4 z4Var, String str) {
        z4Var.getClass();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        HashMap map = z4Var.f177522j;
        if (map.containsKey(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "do cancelRecogQBar:" + str, null);
            try {
                com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, new WebViewLongClickHelper$CancelRecogQBarData(str, ((Long) map.get(str)).longValue()), y5.class, null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewLongClickHelper", e16, "", new Object[0]);
            }
        }
    }

    public static void e(z4 z4Var, ImageQBarDataBean imageQBarDataBean) {
        String str;
        String strSubstring;
        z4Var.getClass();
        try {
            Bundle bundle = new Bundle();
            bundle.putString("preUsername", z4Var.l().getIntent().getStringExtra("preUsername"));
            bundle.putString("preChatName", z4Var.l().getIntent().getStringExtra("preChatName"));
            bundle.putString("rawUrl", z4Var.f177527o.getController().i());
            String stringExtra = z4Var.l().getIntent().getStringExtra("pre_username");
            if (stringExtra == null || !z4Var.f177527o.getController().A.w7(stringExtra)) {
                bundle.putString("pre_username", z4Var.l().getIntent().getStringExtra(com.tencent.mm.ui.x2.f199147p));
            } else {
                bundle.putString("pre_username", stringExtra);
            }
            com.tencent.mm.plugin.webview.permission.d dVarP = z4Var.f177527o.getController().P();
            int i16 = dVarP.f173337k;
            if (i16 == 0) {
                i16 = dVarP.f173336j;
            }
            bundle.putInt("geta8key_init_request_id", i16);
            String str2 = f177506s;
            if (str2 != null && str2.equals(imageQBarDataBean.f149289o) && f177505r != null) {
                String strMa = ((v80.d2) ((w80.i2) bv4.n0.c(w80.i2.class))).ma(String.valueOf(System.currentTimeMillis()));
                com.tencent.mm.vfs.w6.S(strMa, f177505r);
                bundle.putString(com.tencent.mm.ui.x2.f199148q, strMa);
                f177505r = null;
            }
            int iV = z4Var.f177527o.getController().V();
            com.tencent.mm.plugin.webview.stub.v0 v0Var = z4Var.f177527o.getController().A;
            String str3 = imageQBarDataBean.f149281d;
            String str4 = z4Var.f177521i;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                strSubstring = "";
            } else {
                if (str3.length() <= 1024) {
                    str = str3;
                    v0Var.Wd(iV, str3, str4, str, imageQBarDataBean.f149282e, imageQBarDataBean.f149283f, bundle);
                    f177507t = false;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "onMenuItemClick recognize qbcode, imagePath: %s", imageQBarDataBean.f149289o);
                }
                strSubstring = str3.substring(0, 1024);
            }
            str = strSubstring;
            v0Var.Wd(iV, str3, str4, str, imageQBarDataBean.f149282e, imageQBarDataBean.f149283f, bundle);
            f177507t = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "onMenuItemClick recognize qbcode, imagePath: %s", imageQBarDataBean.f149289o);
        } catch (RemoteException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewLongClickHelper", "recognize qbar result failed", null);
        }
    }

    public static void f(z4 z4Var, String str) {
        if (z4Var.q()) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            Intent intent = z4Var.f177527o.getContext().getIntent();
            bundle.putString("serverMsgID", intent.getStringExtra("serverMsgID"));
            bundle.putString("geta8key_username", intent.getStringExtra("geta8key_username"));
            bundle.putString("KPublisherReqId", String.valueOf(z4Var.f177527o.a()));
            bundle.putString("sns_local_id", intent.getStringExtra("sns_local_id"));
            z4Var.f177527o.getController().A.V8(str, z4Var.f177527o.getController().V(), bundle);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewLongClickHelper", "sendImgToFriend fail, ex = " + e16.getMessage(), null);
        }
    }

    public static void g(z4 z4Var, String str) {
        if (z4Var.q()) {
            return;
        }
        try {
            vz1.n3 n3Var = (vz1.n3) bv4.n0.c(vz1.n3.class);
            int iRf = z4Var.f177527o.getController().A.rf(str);
            Activity activityL = z4Var.l();
            com.tencent.mm.ui.widget.snackbar.g gVar = z4Var.f177529q;
            ((com.tencent.mm.pluginsdk.model.q1) n3Var).getClass();
            com.tencent.mm.plugin.fav.ui.o1.g(iRf, 34, activityL, gVar);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewLongClickHelper", "favoriteUrl fail, ex = " + e16.getMessage(), null);
        }
    }

    public final bu0.h0 h() {
        Map map = f177509v;
        if (!((HashMap) map).containsKey(m(this.f177521i))) {
            return new bu0.h0("", false, "", "", 0, 0, "");
        }
        return (bu0.h0) ((HashMap) map).get(m(this.f177521i));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int i() {
        /*
            r7 = this;
            java.lang.String r0 = r7.f177521i
            java.lang.String r1 = "/s"
            java.lang.String r2 = "http://"
            java.lang.String r3 = "https://"
            r4 = 0
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r0)     // Catch: java.lang.Exception -> L46
            if (r5 != 0) goto L50
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L46
            r5.<init>(r3)     // Catch: java.lang.Exception -> L46
            r3 = 2131769704(0x7f103968, float:1.917069E38)
            java.lang.String r6 = com.tencent.mm.sdk.platformtools.w9.a(r3)     // Catch: java.lang.Exception -> L46
            r5.append(r6)     // Catch: java.lang.Exception -> L46
            r5.append(r1)     // Catch: java.lang.Exception -> L46
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> L46
            boolean r5 = r0.startsWith(r5)     // Catch: java.lang.Exception -> L46
            if (r5 != 0) goto L44
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L46
            r5.<init>(r2)     // Catch: java.lang.Exception -> L46
            java.lang.String r2 = com.tencent.mm.sdk.platformtools.w9.a(r3)     // Catch: java.lang.Exception -> L46
            r5.append(r2)     // Catch: java.lang.Exception -> L46
            r5.append(r1)     // Catch: java.lang.Exception -> L46
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Exception -> L46
            boolean r0 = r0.startsWith(r1)     // Catch: java.lang.Exception -> L46
            if (r0 == 0) goto L50
        L44:
            r4 = 1
            goto L50
        L46:
            r0 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r2 = "MicroMsg.WebViewLongClickHelper"
            java.lang.String r3 = "isMpUrl"
            com.tencent.mm.sdk.platformtools.m2.n(r2, r0, r3, r1)
        L50:
            if (r4 == 0) goto L54
            r0 = 5
            return r0
        L54:
            r0 = 3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.z4.i():int");
    }

    public final String j() {
        String strA0 = this.f177527o.getController().a0();
        this.f177521i = strA0;
        if (com.tencent.mm.sdk.platformtools.x8.K0(strA0)) {
            this.f177521i = this.f177527o.getController().i();
        }
        return this.f177521i;
    }

    public final boolean k() {
        try {
            return this.f177527o.getController().A.isSDCardAvailable();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewLongClickHelper", "onCreateContextMenu fail, ex = " + e16.getMessage(), null);
            return false;
        }
    }

    public Activity l() {
        return (Activity) this.f177526n.get();
    }

    public final String m(String url) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(url)) {
            return "";
        }
        if (!((url == null || rg0.j1.s(sj1.u.class) == null) ? false : ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).n(url))) {
            return url;
        }
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
        kotlin.jvm.internal.o.g(url, "url");
        return com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.n(url);
    }

    public void n() {
        MMWebView mMWebView;
        if (q() || (mMWebView = this.f177527o.getController().f171880a) == null) {
            return;
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_webview_long_press_test_enable, 0) == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "WebViewLongPress AB Test Enabled", null);
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_webview_long_press_menu_duration, 500);
            if (iSa < 150 || iSa > 2500) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewLongClickHelper", "WebViewLongPress  is invalid, time = %d", Integer.valueOf(iSa));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "WebViewLongPress Set Time: %d", Integer.valueOf(iSa));
                mMWebView.getSettings().a(iSa);
            }
        }
        mMWebView.setOnLongClickListener(new l5(this, mMWebView));
    }

    public final boolean o() {
        String stringExtra = l().getIntent().getStringExtra("sentUsername");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        int iK0 = this.f177527o.getController().k0(stringExtra);
        if (iK0 == 53 || iK0 == 52) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "isAllowScanQRCode open link not allow to ScanQRCode", null);
            return false;
        }
        try {
            if (this.f177527o.getController().A != null) {
                return this.f177527o.getController().A.tg();
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewLongClickHelper", "invoker is null", null);
            return false;
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewLongClickHelper", "unable get config for Scan QRCode" + e16.getMessage(), null);
            return false;
        }
    }

    public final boolean p() {
        Map map = f177508u;
        if (!((HashMap) map).containsKey(m(this.f177521i))) {
            return false;
        }
        return ((Boolean) ((HashMap) map).get(m(this.f177521i))).booleanValue();
    }

    public boolean q() {
        return l() == null || this.f177527o == null || l().isFinishing();
    }

    public final boolean r(String str) {
        if (q()) {
            return false;
        }
        if (!k()) {
            return true;
        }
        this.f177514b = str;
        if (this.f177518f == null) {
            this.f177518f = new com.tencent.mm.ui.widget.dialog.i1((Context) l(), 1, false);
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f177518f;
        i1Var.f198461i = new m5(this);
        i1Var.f198469q = new n5(this, str);
        i1Var.p(new o5(this));
        if (!l().isFinishing()) {
            if ((p() && com.tencent.mm.sdk.platformtools.x8.L0(this.f177513a)) ? false : true) {
                this.f177518f.u();
            }
        }
        return this.f177518f.i();
    }

    public final boolean s(com.tencent.xweb.d1 d1Var) {
        boolean zR = r(d1Var.f204229b);
        MMWebView mMWebView = this.f177527o.getController().f171880a;
        com.tencent.mm.plugin.webview.permission.v vVar = this.f177527o.getController().Q;
        if (com.tencent.mm.sdk.platformtools.x8.L0(this.f177513a) && vVar != null && vVar.b().a() && o()) {
            this.f177516d = d1Var;
            vk4.s sVar = new vk4.s();
            this.f177517e = sVar;
            sVar.a(mMWebView, this.f177528p);
        }
        return zR;
    }

    public final boolean t(com.tencent.xweb.d1 d1Var) {
        boolean zR = r(d1Var.f204229b);
        MMWebView mMWebView = this.f177527o.getController().f171880a;
        com.tencent.mm.plugin.webview.permission.v vVar = this.f177527o.getController().Q;
        if (com.tencent.mm.sdk.platformtools.x8.L0(this.f177513a) && vVar != null && vVar.b().a() && o()) {
            this.f177515c = d1Var;
            vk4.s sVar = new vk4.s();
            this.f177517e = sVar;
            sVar.a(mMWebView, this.f177528p);
        }
        return zR;
    }

    public void u() {
        w80.g2 g2Var = this.f177519g;
        if (g2Var != null) {
            ((ScanCodeSheetItemLogic) g2Var).f149309d = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f177518f;
        if (i1Var != null) {
            i1Var.k();
            this.f177518f = null;
        }
        vk4.s sVar = this.f177517e;
        if (sVar != null) {
            sVar.b();
        }
        this.f177527o = null;
    }

    public final void v() {
        ArrayList arrayList = this.f177513a;
        if (com.tencent.mm.sdk.platformtools.x8.L0(arrayList)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewLongClickHelper", "processGetWXACodeNickName mImageQBarDataList nil", null);
            return;
        }
        if (arrayList.size() != 1) {
            return;
        }
        ImageQBarDataBean imageQBarDataBean = (ImageQBarDataBean) arrayList.get(0);
        w80.c2 c2Var = (w80.c2) bv4.n0.c(w80.c2.class);
        int i16 = imageQBarDataBean.f149282e;
        String str = imageQBarDataBean.f149281d;
        ((v80.z1) c2Var).getClass();
        if (com.tencent.mm.plugin.scanner.y0.e(i16, str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "processGetWXACodeNickName", null);
            w80.g2 g2Var = this.f177519g;
            int i17 = imageQBarDataBean.f149282e;
            String str2 = imageQBarDataBean.f149281d;
            String str3 = this.f177521i;
            w80.x1 x1Var = new w80.x1(str2);
            x1Var.f389784b = 4;
            x1Var.f389785c = str3;
            ((ScanCodeSheetItemLogic) g2Var).i(i17, x1Var);
        }
    }
}
