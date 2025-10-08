package com.tencent.mm.plugin.webview.ui.tools;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WebviewFullSnapshotActionReportStruct;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.widget.WebViewSearchContentInputFooter;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import gf5.fz;
import gf5.kb0;
import gf5.tc0;
import gf5.vc0;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public class a6 extends a implements tw4.r4 {
    public String A;
    public com.tencent.mm.pluginsdk.model.j2 B;
    public final int C;
    public final boolean D;
    public com.tencent.mm.pluginsdk.model.d2 E;
    public boolean F;
    public boolean G;
    public final Set H;
    public final Set I;

    /* renamed from: J */
    public com.tencent.mm.ui.widget.dialog.i1 f173835J;
    public long K;
    public tw4.g4 L;
    public ArrayList M;
    public Boolean N;
    public String O;
    public AppBrandOpenMaterialCollection P;
    public ra1.z0 Q;
    public h7 R;
    public long S;

    /* renamed from: b */
    public final Map f173836b;

    /* renamed from: c */
    public final Map f173837c;

    /* renamed from: d */
    public final com.tencent.mm.sdk.platformtools.u2 f173838d;

    /* renamed from: e */
    public final HashMap f173839e;

    /* renamed from: f */
    public final zj4.x f173840f;

    /* renamed from: g */
    public ResolveInfo f173841g;

    /* renamed from: h */
    public final HashMap f173842h;

    /* renamed from: i */
    public final vk4.m0 f173843i;

    /* renamed from: j */
    public View f173844j;

    /* renamed from: k */
    public String f173845k;

    /* renamed from: l */
    public final HashMap f173846l;

    /* renamed from: m */
    public final boolean f173847m;

    /* renamed from: n */
    public final boolean f173848n;

    /* renamed from: o */
    public boolean f173849o;

    /* renamed from: p */
    public f7 f173850p;

    /* renamed from: q */
    public com.tencent.mm.plugin.webview.ui.tools.floatball.v f173851q;

    /* renamed from: r */
    public int f173852r;

    /* renamed from: s */
    public int f173853s;

    /* renamed from: t */
    public long f173854t;

    /* renamed from: u */
    public w3 f173855u;

    /* renamed from: v */
    public final List f173856v;

    /* renamed from: w */
    public final List f173857w;

    /* renamed from: x */
    public List f173858x;

    /* renamed from: y */
    public List f173859y;

    /* renamed from: z */
    public String f173860z;

    public a6(WebViewUI webViewUI) {
        super(webViewUI);
        this.f173836b = new HashMap();
        this.f173837c = new HashMap();
        this.f173838d = new com.tencent.mm.sdk.platformtools.u2(12);
        this.f173839e = new HashMap();
        this.f173840f = new zj4.x(1);
        this.f173841g = null;
        this.f173842h = new HashMap();
        this.f173843i = new vk4.m0();
        this.f173844j = null;
        this.f173846l = new HashMap();
        this.f173847m = false;
        this.f173848n = false;
        this.f173849o = false;
        this.f173850p = f7.DEFAULT;
        this.f173851q = null;
        this.f173852r = 0;
        this.f173853s = 0;
        this.f173854t = 0L;
        this.f173855u = null;
        this.f173856v = new LinkedList();
        this.f173857w = new LinkedList();
        this.f173858x = new LinkedList();
        this.f173859y = new LinkedList();
        this.f173860z = null;
        this.A = null;
        this.B = null;
        this.C = 5;
        this.D = false;
        this.E = null;
        this.F = true;
        this.G = false;
        this.H = new HashSet();
        this.I = new w6(this);
        this.K = 0L;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = null;
        this.S = 0L;
        int i16 = webViewUI.getResources().getDisplayMetrics().widthPixels;
        int i17 = webViewUI.getResources().getDisplayMetrics().heightPixels;
        boolean zL = vk4.i.l(webViewUI.t7());
        this.f173847m = zL;
        this.f173848n = vk4.i.k(webViewUI.t7());
        if (zL) {
            this.C = 6;
        }
        this.D = ((x60.g) ((bs.x) bv4.n0.c(bs.x.class))).da(this.C);
        this.f173855u = new w3(this);
    }

    public static void e(a6 a6Var, MenuItem menuItem) {
        a6Var.getClass();
        if (menuItem instanceof tw4.h4) {
            String str = ((tw4.h4) menuItem).f367670z;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str) || str.equals(a6Var.c().f173760g.getUrl())) {
                return;
            }
            a6Var.c().b8(str, null, false);
        }
    }

    public static boolean f(a6 a6Var) {
        a6Var.getClass();
        try {
            return a6Var.c().C1.A.gf("favorite");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewMenuHelper", e16, "", new Object[0]);
            return false;
        }
    }

    public static Bitmap g(a6 a6Var, Drawable drawable) {
        a6Var.getClass();
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Rect bounds = drawable.getBounds();
        int iWidth = !bounds.isEmpty() ? bounds.width() : drawable.getIntrinsicWidth();
        int iHeight = !bounds.isEmpty() ? bounds.height() : drawable.getIntrinsicHeight();
        if (iWidth <= 0) {
            iWidth = 1;
        }
        if (iHeight <= 0) {
            iHeight = 1;
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iHeight));
        arrayList.add(Integer.valueOf(iWidth));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewMenuHelper", "convertDrawableToRoundedBitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/webview/ui/tools/WebViewMenuHelper", "convertDrawableToRoundedBitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        drawable.setBounds(bounds);
        return bitmapCreateBitmap;
    }

    public static void h(a6 a6Var, tw4.g4 g4Var, List list, int i16) {
        a6Var.getClass();
        list.clear();
        for (int i17 = 0; i17 < g4Var.size(); i17++) {
            ((tw4.h4) g4Var.getItem(i17)).G = new i6(a6Var, list, i17, i16);
        }
    }

    public boolean A() {
        w3 w3Var = this.f173855u;
        if (w3Var != null && w3Var.i()) {
            return true;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f173835J;
        if (i1Var == null) {
            return false;
        }
        return i1Var.i();
    }

    public final boolean B() {
        WebViewUI webViewUIC = c();
        return webViewUIC != null && webViewUIC.F.f424325c;
    }

    public final void C() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "JumpToReadArticle", null);
        if (c().f173806x0 != null) {
            gj4.m mVar = c().f173806x0;
            if (!mVar.f247431i) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onArticleReadBtnClicked fail, not ready", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onArticleReadBtnClicked", null);
                com.tencent.mm.sdk.platformtools.x3.h(new gj4.j0(mVar, gj4.x2.c("onArticleReadingBtnClicked", new HashMap(), mVar.f247439q, mVar.f247440r)));
            }
        }
    }

    public final void D(boolean z16) throws PackageManager.NameNotFoundException {
        ra1.z0 z0Var;
        com.tencent.mm.plugin.appbrand.service.m4 m4Var = (com.tencent.mm.plugin.appbrand.service.m4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m4.class);
        if (m4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewMenuHelper", "loadOpenMaterialsIfNeedAndEnhanceBottomSheet, openMaterialService is null", null);
            return;
        }
        ra1.p pVar = (ra1.p) m4Var;
        if (!pVar.Ba(ta1.g.WEB_VIEW)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "loadOpenMaterialsIfNeedAndEnhanceBottomSheet, openMaterialService is disabled", null);
            return;
        }
        WebViewUI webViewUIC = c();
        if (webViewUIC == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewMenuHelper", "loadOpenMaterialsIfNeedAndEnhanceBottomSheet, webViewUI is null", null);
            return;
        }
        com.tencent.mm.plugin.webview.core.c3 c3Var = webViewUIC.C1;
        if (c3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewMenuHelper", "loadOpenMaterialsIfNeedAndEnhanceBottomSheet, controller is null", null);
            return;
        }
        String strL0 = c3Var.l0();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strL0)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewMenuHelper", "loadOpenMaterialsIfNeedAndEnhanceBottomSheet, url is empty", null);
            rd5.u0 u0Var = rd5.t0.f344539d;
            l6 l6Var = new l6(this, z16);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(l6Var, 1000L, false);
            return;
        }
        if (z16 && (z0Var = this.Q) != null) {
            z0Var.dead();
            this.Q = null;
        }
        if (!strL0.equals(this.O)) {
            pVar.ma(new MaterialModel("text/html", "html", strL0), new g7(this, strL0, pVar));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "loadOpenMaterialsIfNeedAndEnhanceBottomSheet, already load", null);
            p(pVar);
        }
    }

    public final void E(boolean z16, String str, String str2, com.tencent.mm.plugin.webview.permission.d dVar, Intent intent) {
        if (!z16) {
            oq4.l.j(c(), "webview", ".ui.tools.WebViewUI", intent, null);
            return;
        }
        if (!qy1.d.g().l("clicfg_webview_expose_config_switch_android", false, false, true)) {
            oq4.l.j(c(), "webview", ".ui.tools.WebViewUI", intent, null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("appId", "wxalited4df4810a40b1d9ddc0cbea44d263fd9");
        bundle.putString("query", "{\"scene\":34}");
        Bundle bundle2 = new Bundle();
        bundle2.putString("k_expose_url", str);
        bundle2.putString("k_expose_raw_url", c().t7());
        bundle2.putInt("k_expose_web_scene", c().C1.k0(str2));
        bundle2.putInt("lastGetA8KeyRequestId", dVar.f173336j);
        bundle.putBundle(WxaLiteAppInfo.KEY_EXTRA_DATA, bundle2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "open liteapp:wxalited4df4810a40b1d9ddc0cbea44d263fd9,page:", null);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(c(), bundle, true, false, new s6(this, intent));
    }

    public void F() {
        cd cdVarC = c().f173777n2.c(c().l7());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "brandInfo.sendArticleReadingBtnClicked = " + cdVarC.f174012l, null);
        if (cdVarC.f174012l) {
            C();
            return;
        }
        String strL7 = c().l7();
        cd cdVarC2 = c().f173777n2.c(strL7);
        if (cdVarC2 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewMenuHelper", "tryTingReadArticle fail, brandInfo is null, currentUrl:%s", strL7);
            return;
        }
        kb0 kb0VarA = cdVarC2.a();
        fz fzVarD = kb0VarA.d();
        if (fzVarD != null) {
            fzVarD.A(2);
        }
        x74.e eVar = new x74.e();
        eVar.f421298d = false;
        vc0 vc0Var = vc0.TingScene_MpArticleSharePanelRead;
        eVar.f421297c = 1104;
        ((f74.a) ((vj.o6) bv4.n0.c(vj.o6.class))).Ba("webview", kb0VarA, eVar);
        Z(2);
        b94.l3 l3VarIa = ((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ia();
        if (l3VarIa != null) {
            ((b94.n3) l3VarIa).j0(tc0.TingReportAction_ReadButtonClicked, vc0Var, kb0VarA, null, null);
        }
    }

    public void G() {
        com.tencent.mm.plugin.webview.model.o5.a(c().t7(), 3, 1);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(157L, 6L, 1L, false);
        r();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x009f A[LOOP:0: B:65:0x009b->B:67:0x009f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d3 A[LOOP:1: B:69:0x00d1->B:70:0x00d3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0175 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void H() {
        /*
            Method dump skipped, instructions count: 561
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.a6.H():void");
    }

    public void I() {
        com.tencent.mm.plugin.webview.model.o5.a(c().t7(), 34, 1);
        c().f173801v2.B(false);
        if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).n(c().l7())) {
            HashMap map = new HashMap();
            map.put("state", 0);
            c().f173806x0.g0("onPageStarStateChanged", map, null);
        }
    }

    public void J() {
        X(5);
        com.tencent.mm.sdk.platformtools.b0.e(c().C1.l0());
        co.a.makeText(c(), c().getString(R.string.laa), 0).show();
    }

    public void K() throws Resources.NotFoundException {
        com.tencent.mm.plugin.webview.model.o5.a(c().t7(), 8, 1);
        if (c().f173802w.getVisibility() == 8) {
            c().f173802w.startAnimation(AnimationUtils.loadAnimation(c(), R.anim.bu));
            View view = c().f173802w;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewMenuHelper", "readerModeFont", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/WebViewMenuHelper", "readerModeFont", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(c(), R.anim.bv);
        animationLoadAnimation.setAnimationListener(new g6(this));
        c().f173802w.startAnimation(animationLoadAnimation);
        View view2 = c().f173802w;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewMenuHelper", "readerModeFont", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/WebViewMenuHelper", "readerModeFont", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void L() {
        com.tencent.mm.plugin.webview.model.o5.a(c().t7(), 33, 1);
        if (c().j7() != 16) {
            c().f173807x1.a(false);
        }
        c().f173801v2.B(true);
        if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).n(c().l7())) {
            HashMap map = new HashMap();
            map.put("state", 1);
            c().f173806x0.g0("onPageStarStateChanged", map, null);
        }
    }

    public void M(MenuItem menuItem) {
        com.tencent.mm.plugin.webview.ui.tools.floatball.w wVar = c().f173783p2;
        if (wVar != null) {
            wVar.H1(true, 2);
        }
        com.tencent.mm.plugin.webview.ui.tools.floatball.n nVar = c().f173786q2;
        if (nVar != null) {
            nVar.H1(true, 2);
        }
        if ((menuItem instanceof tw4.h4) && ((tw4.h4) menuItem).f367651d) {
            ((vt.f0) ((wt.d0) bv4.n0.c(wt.d0.class))).da(this.f173847m ? wt.c0.f416954e : wt.c0.f416955f);
        }
    }

    public void N() throws PendingIntent.CanceledException {
        com.tencent.mm.plugin.webview.permission.d dVarP = c().C1 != null ? c().C1.P() : null;
        if (dVarP != null) {
            com.tencent.mm.plugin.webview.model.o5.a(c().t7(), 13, 1, "", "", "", 0, "", dVarP.f173332f, Integer.valueOf(dVarP.f173336j), dVarP.A, dVarP.f173348v, Integer.valueOf(dVarP.F), Integer.valueOf(dVarP.G));
        }
        if (this.f173841g != null) {
            c().m8(this.f173841g);
            return;
        }
        WebViewUI webViewUIC = c();
        com.tencent.mm.plugin.webview.stub.v0 v0Var = webViewUIC.B1;
        com.tencent.mm.plugin.webview.modeltools.h hVar = webViewUIC.R2;
        hVar.getClass();
        if (webViewUIC.isFinishing()) {
            return;
        }
        hVar.f173204a = new WeakReference(this);
        String strL7 = webViewUIC.l7();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strL7)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrowserChooserHelper", "open in browser fail, url is null", null);
            return;
        }
        if (v0Var != null) {
            try {
                strL7 = v0Var.i3(strL7);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrowserChooserHelper", "showAndOpenInBrowser, getShareUrl, exception = %s", e16);
            }
        }
        if (!strL7.startsWith("http://") && !strL7.startsWith("https://")) {
            strL7 = "http://".concat(strL7);
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strL7));
        try {
            if (com.tencent.mm.sdk.platformtools.x8.P0(webViewUIC) || com.tencent.mm.sdk.platformtools.a0.c()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrowserChooserHelper", "open in browser %b/%b", Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.P0(webViewUIC)), Boolean.valueOf(com.tencent.mm.sdk.platformtools.a0.c()));
                if (eo.h.c(29)) {
                    PendingIntent.getActivity(webViewUIC, 0, intent, eo.g0.a(134217728)).send(webViewUIC, 1, null, new com.tencent.mm.plugin.webview.modeltools.a(hVar), null);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(webViewUIC, arrayList.toArray(), "com/tencent/mm/plugin/webview/modeltools/BrowserChooserHelper", "showAndOpenInBrowser", "(Lcom/tencent/mm/plugin/webview/ui/tools/WebViewUI;Lcom/tencent/mm/plugin/webview/stub/WebViewStub_AIDL;Lcom/tencent/mm/plugin/webview/ui/tools/WebViewMenuHelper;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    webViewUIC.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(webViewUIC, "com/tencent/mm/plugin/webview/modeltools/BrowserChooserHelper", "showAndOpenInBrowser", "(Lcom/tencent/mm/plugin/webview/ui/tools/WebViewUI;Lcom/tencent/mm/plugin/webview/stub/WebViewStub_AIDL;Lcom/tencent/mm/plugin/webview/ui/tools/WebViewMenuHelper;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            } else {
                webViewUIC.startActivityForResult(zj4.r.a(webViewUIC, intent, strL7, true), 205);
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrowserChooserHelper", "open in browser failed : %s", e17.getMessage());
        }
    }

    public void O() {
        com.tencent.mm.plugin.webview.model.o5.a(c().t7(), 10, 1);
        WebViewUI webViewUIC = c();
        if (webViewUIC.f173807x1.c()) {
            webViewUIC.f173807x1.a(false);
        }
        com.tencent.mm.plugin.webview.core.c3 c3Var = webViewUIC.C1;
        if (c3Var != null) {
            c3Var.K0();
        }
        if (webViewUIC.f173758f2 == null || TextUtils.isEmpty(webViewUIC.getMMTitle())) {
            return;
        }
        webViewUIC.f173758f2.f346807d = true;
    }

    public void P() {
        pk4.d0 d0Var = new pk4.d0();
        WebViewUI webViewUI = c();
        kotlin.jvm.internal.o.g(webViewUI, "webViewUI");
        d0Var.g(webViewUI, false, false, null);
        WebviewFullSnapshotActionReportStruct webviewFullSnapshotActionReportStruct = new WebviewFullSnapshotActionReportStruct();
        webviewFullSnapshotActionReportStruct.f60044e = 2L;
        webviewFullSnapshotActionReportStruct.f60046g = 2L;
        webviewFullSnapshotActionReportStruct.p(c().l7());
        webviewFullSnapshotActionReportStruct.k();
    }

    public void Q() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(480L, 1L, 1L, false);
        com.tencent.mm.plugin.webview.model.o5.a(c().t7(), 28, 1);
        if (c().I.isShown()) {
            return;
        }
        c().I.c();
        c().I.f176916e.setText("");
        WebViewSearchContentInputFooter webViewSearchContentInputFooter = c().I;
        webViewSearchContentInputFooter.setVisibility(0);
        com.tencent.mm.plugin.webview.ui.tools.widget.n7 n7Var = webViewSearchContentInputFooter.f176921m;
        if (n7Var != null) {
            n7Var.onShow();
        }
        webViewSearchContentInputFooter.f176916e.requestFocus();
        webViewSearchContentInputFooter.postDelayed(new com.tencent.mm.plugin.webview.ui.tools.widget.m7(webViewSearchContentInputFooter), 100L);
    }

    public void R() {
        com.tencent.mm.plugin.webview.model.o5.a(c().t7(), 15, 1);
        c().f173806x0.i("sendEmail", true);
        gj4.m mVar = c().f173806x0;
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSendMail fail, not ready", null);
            return;
        }
        mVar.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + gj4.x2.c("menu:share:email", new HashMap(), mVar.f247439q, mVar.f247440r) + ")", null);
    }

    public void S() {
        com.tencent.mm.plugin.webview.model.o5.a(c().t7(), 17, 1);
        c().f173806x0.i("shareQQ", true);
        gj4.m mVar = c().f173806x0;
        HashMap mapU = u();
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "onShareQQ not ready", null);
            mVar.u0(mVar.w(mapU), "shareQQ");
            return;
        }
        Bundle bundleV = mVar.v(1);
        if (bundleV != null && bundleV.getBoolean("WebViewShare_reslut", false)) {
            mVar.u0(bundleV, "shareQQ");
            return;
        }
        mVar.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + gj4.x2.c("menu:share:qq", new HashMap(), mVar.f247439q, mVar.f247440r) + ")", null);
    }

    public void T() {
        com.tencent.mm.plugin.webview.model.o5.a(c().t7(), 24, 1);
        c().f173806x0.i("shareQZone", true);
        gj4.m mVar = c().f173806x0;
        HashMap mapU = u();
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "onShareQZone not ready", null);
            mVar.u0(mVar.w(mapU), "shareQZone");
            return;
        }
        Bundle bundleV = mVar.v(1);
        if (bundleV != null && bundleV.getBoolean("WebViewShare_reslut", false)) {
            mVar.u0(bundleV, "shareQZone");
            return;
        }
        mVar.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + gj4.x2.c("menu:share:QZone", new HashMap(), mVar.f247439q, mVar.f247440r) + ")", null);
    }

    public void U() {
        X(2);
        HashMap map = this.f173846l;
        c0(map.containsKey(c().f173760g.getUrl()) ? ((Integer) map.get(c().f173760g.getUrl())).intValue() : 0, 0);
    }

    public void V() {
        com.tencent.mm.plugin.webview.model.o5.a(c().t7(), 27, 1);
        d0();
    }

    public void W() {
        if (((vi4.p0) c().f173777n2.f174072g.f171715h.getValue()) != vi4.p0.f382888f) {
            HashMap map = new HashMap();
            map.put("translate_to_language", com.tencent.mm.sdk.platformtools.k2.c(c()));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("webview_menu_translate_full_text_btn", "view_clk", map, 30223);
        }
        if (c().X7()) {
            c().f173777n2.f174072g.e(vi4.b0.f382819d);
        } else {
            c().p8(new u6(this));
        }
    }

    public void X(int i16) {
        if (c() == null || c().isFinishing()) {
            return;
        }
        com.tencent.mm.plugin.webview.permission.d dVarP = c().C1.P();
        com.tencent.mm.plugin.webview.model.o5.a(c().l7(), Integer.valueOf(i16), 1, b().getStringExtra("KPublisherId"), b().getStringExtra("KAppId"), b().getStringExtra("srcUsername"), 0, "", dVarP.f173332f, Integer.valueOf(dVarP.f173336j), dVarP.A, dVarP.f173348v, Integer.valueOf(dVarP.F), Integer.valueOf(dVarP.G), Integer.valueOf(dVarP.d()), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0112 A[PHI: r10
  0x0112: PHI (r10v7 java.lang.String) = (r10v6 java.lang.String), (r10v22 java.lang.String) binds: [B:102:0x00cd, B:107:0x00f3] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Y(int r34, int r35, int r36, com.tencent.mm.plugin.webview.model.n5 r37) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.a6.Y(int, int, int, com.tencent.mm.plugin.webview.model.n5):void");
    }

    public final void Z(int i16) {
        WebViewUI webViewUIC;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.S >= 1000 && (webViewUIC = c()) != null) {
            this.S = jCurrentTimeMillis;
            String strL7 = webViewUIC.l7();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (strL7 == null) {
                strL7 = "";
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29209, Long.valueOf(jCurrentTimeMillis), 2, Integer.valueOf(i16), strL7.replaceAll(",", ";"));
        }
    }

    @Override // tw4.r4
    public void a(View view, int i16, MenuItem menuItem) {
        zh1.u uVarAa;
        if (menuItem.getItemId() != 58 || (uVarAa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).aa()) == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("btn_scene", Integer.valueOf(((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).n(c().l7()) ? 4 : 5));
        uVarAa.c(view, map, Long.valueOf(this.K));
        if ((menuItem instanceof tw4.h4) && ((tw4.h4) menuItem).f367651d) {
            ((vt.f0) ((wt.d0) bv4.n0.c(wt.d0.class))).ma(this.f173847m ? wt.c0.f416954e : wt.c0.f416955f);
        }
    }

    public void a0(boolean z16, boolean z17) {
        WebViewUI webViewUIC;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.S >= 1000 && (webViewUIC = c()) != null) {
            this.S = jCurrentTimeMillis;
            String strL7 = webViewUIC.l7();
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (strL7 == null) {
                strL7 = "";
            }
            String strReplaceAll = strL7.replaceAll(",", ";");
            if (z16) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29209, Long.valueOf(jCurrentTimeMillis), 1, 1, strReplaceAll);
            }
            if (z17) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29209, Long.valueOf(jCurrentTimeMillis), 1, 2, strReplaceAll);
            }
        }
    }

    public final void b0(String str) {
        c().f173806x0.i("sendAppMessage", false);
        gj4.m mVar = c().f173806x0;
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSendToEnterprise fail, not ready", null);
            return;
        }
        HashMap map = new HashMap();
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "enterprise");
        mVar.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + gj4.x2.c("menu:share:appmessage", map, mVar.f247439q, mVar.f247440r) + ")", null);
        try {
            mVar.f247435m.G6("connector_local_send", str, mVar.f247442t);
            mVar.f247435m.G6(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "enterprise", mVar.f247442t);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "jsapiBundlePutString, ex = " + e16.getMessage(), null);
        }
    }

    public final void c0(int i16, int i17) {
        c().f173806x0.i(com.tencent.mm.plugin.appbrand.jsapi.share.d1.NAME, true);
        c().f173806x0.j0(i16, u(), i17);
        c().f173752d2.i("mm_share_sns_count");
    }

    public final void d0() {
        String strL0 = c().C1.l0();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strL0)) {
            strL0 = c().t7();
        }
        try {
            strL0 = "weread://mp?url=" + eo.r0.b(strL0, ProtocolPackage.ServerEncoding);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewMenuHelper", "encode url failed ; %s", e16.getMessage());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "now url = %s", strL0);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strL0));
        intent.addFlags(268435456);
        if (!com.tencent.mm.sdk.platformtools.x8.I0(c(), intent, true, false)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewMenuHelper", "not availble app match this intent", null);
            return;
        }
        try {
            WebViewUI webViewUIC = c();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(webViewUIC, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewMenuHelper", "shareToWeRead", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            webViewUIC.startActivity((Intent) arrayList.get(0));
            ie0.a.f(webViewUIC, "com/tencent/mm/plugin/webview/ui/tools/WebViewMenuHelper", "shareToWeRead", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewMenuHelper", e17, "", new Object[0]);
        }
    }

    public boolean e0(JsapiPermissionWrapper jsapiPermissionWrapper, int i16) {
        return jsapiPermissionWrapper != null && jsapiPermissionWrapper.d(i16) == 10;
    }

    public void f0() {
        g0(0L, new ArrayList(), false, false, -1, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g0(long r18, java.util.ArrayList r20, boolean r21, boolean r22, int r23, int r24) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 905
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.a6.g0(long, java.util.ArrayList, boolean, boolean, int, int):void");
    }

    public void h0(String str, int i16) {
        if (c().f173806x0 != null) {
            Bundle bundle = new Bundle();
            bundle.putInt(str, i16);
            gj4.m mVar = c().f173806x0;
            mVar.getClass();
            try {
                mVar.f247435m.Qe(21, bundle, mVar.f247442t);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiHandler", e16, "", new Object[0]);
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "updateJsapiArgsBundleKV, ex = " + e16, null);
            }
        }
    }

    public final void i(tw4.g4 g4Var, String str, Drawable drawable, Bitmap bitmap, boolean z16, boolean z17) {
        if (this.f173835J == null) {
            return;
        }
        if (!z17) {
            if (n(g4Var, Math.max(0, g4Var.y(7)), drawable, str, z16)) {
                this.f173835J.j();
            }
        } else {
            rd5.u0 u0Var = rd5.t0.f344539d;
            k6 k6Var = new k6(this, g4Var, drawable, str, z16);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(k6Var, 100L, false);
        }
    }

    public void j() {
        String strI7 = c().i7(c().C1.f171928y);
        String stringExtra = b().getStringExtra("shortcut_user_name");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strI7) || com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewMenuHelper", "addShortcut, appid or username is null", null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("KAppId", strI7);
        bundle.putString("shortcut_user_name", stringExtra);
        bundle.putInt("webviewui_binder_id", hashCode());
        try {
            c().C1.A.f1(80, bundle);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewMenuHelper", "addShortcut, e = " + e16.getMessage(), null);
        }
    }

    public void k() {
        String strL7 = c().l7();
        cd cdVarC = c().f173777n2.c(strL7);
        if (cdVarC == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewMenuHelper", "addToTingLaterPlayList fail, brandInfo is null, currentUrl:%s", strL7);
            return;
        }
        vc0 vc0Var = vc0.TingScene_MpArticleSharePanelRead;
        kb0 kb0VarA = cdVarC.a();
        fz fzVarD = kb0VarA.d();
        ((pa0.q1) ((vj.d8) bv4.n0.c(vj.d8.class))).aa(c(), vc0Var, fzVarD, null, 0, 0, null, null, null);
        Z(1);
        b94.l3 l3VarIa = ((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ia();
        if (l3VarIa != null) {
            ((b94.n3) l3VarIa).j0(tc0.TingReportAction_AddToListenLaterList, vc0Var, kb0VarA, null, null);
        }
        HashMap map = new HashMap();
        map.put("view_id", "tyt_listen_later");
        map.put("currscene", 1104);
        map.put("which_button", 21);
        map.put("actionbizinfo", f74.u4.f(c().l7()));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("view_clk", null, map, 5, false);
    }

    public boolean l(int i16) {
        return B() ? i16 == 6 || i16 == 10 : !this.F || this.H.contains(Integer.valueOf(i16));
    }

    public boolean m(int i16) {
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) ((HashMap) this.f173836b).get(c().f173760g.getUrl());
        return sparseBooleanArray == null || !sparseBooleanArray.get(i16, false);
    }

    public final boolean n(tw4.g4 g4Var, int i16, Drawable drawable, String str, boolean z16) {
        if (g4Var == null) {
            return false;
        }
        if (g4Var.findItem(45) != null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewMenuHelper", "doAddDefaultBrowserMenuItem has added and ignore", null);
            return false;
        }
        MenuItem menuItemE = g4Var.e(45, i16, str, 0, 0, z16);
        tw4.h4 h4Var = (tw4.h4) menuItemE;
        h4Var.f367659o = TextUtils.TruncateAt.END;
        h4Var.f367667w = false;
        ((tw4.h4) menuItemE).setIcon(drawable);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.a6.o(java.lang.String):void");
    }

    public final void p(com.tencent.mm.plugin.appbrand.service.m4 m4Var) throws PackageManager.NameNotFoundException {
        if (this.P == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "enhanceBottomSheet, openMaterialCollection is null", null);
            return;
        }
        if (this.f173835J == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "enhanceBottomSheet, mmBottomSheet is null", null);
            return;
        }
        WebViewUI webViewUIC = c();
        if (webViewUIC == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewMenuHelper", "enhanceBottomSheet, webViewUI is null", null);
            return;
        }
        this.E = new com.tencent.mm.pluginsdk.model.d2("text/html", webViewUIC.C1.l0());
        long longExtra = b().getLongExtra("msg_id", Long.MIN_VALUE);
        String stringExtra = b().getStringExtra("msg_talker");
        com.tencent.mm.pluginsdk.model.d2 d2Var = this.E;
        d2Var.f178982e = stringExtra;
        d2Var.f178981d = longExtra;
        d2Var.f178984g = this.C;
        d2Var.f178985h = b().getIntExtra("geta8key_scene", 0);
        if (this.D) {
            if (this.f173835J.X1) {
                return;
            }
            com.tencent.mm.pluginsdk.model.j2 j2VarAa = ((x60.g) ((bs.x) bv4.n0.c(bs.x.class))).aa(webViewUIC, this.E);
            this.B = j2VarAa;
            if (j2VarAa != null) {
                JsapiPermissionWrapper jsapiPermissionWrapperQ7 = c().q7();
                z = rg0.m.i() != 0;
                if (l(26) && x(jsapiPermissionWrapperQ7, 278) && com.tencent.mm.plugin.webview.stub.a.b(c(), c().f173760g.getUrl()) && m(26)) {
                    com.tencent.mm.pluginsdk.model.m0 m0Var = new com.tencent.mm.pluginsdk.model.m0("web_open_by_wereader");
                    m0Var.f179079e = !e0(jsapiPermissionWrapperQ7, 278);
                    m0Var.f179078d = Integer.valueOf(R.raw.bottomsheet_icon_weread);
                    m0Var.f179076b = c().getString(R.string.obj);
                    m0Var.f179080f = new com.tencent.mm.pluginsdk.model.l0() { // from class: com.tencent.mm.plugin.webview.ui.tools.a6$$a
                        @Override // com.tencent.mm.pluginsdk.model.l0
                        public final void a(Context context) {
                            a6 a6Var = this.f173861a;
                            com.tencent.mm.plugin.webview.model.o5.a(a6Var.c().t7(), 27, 1);
                            a6Var.d0();
                        }
                    };
                    com.tencent.mm.pluginsdk.ui.otherway.t tVar = (com.tencent.mm.pluginsdk.ui.otherway.t) this.B;
                    tVar.getClass();
                    com.tencent.mm.pluginsdk.ui.otherway.u uVar = new com.tencent.mm.pluginsdk.ui.otherway.u();
                    uVar.f180581g = m0Var;
                    tVar.a(ph5.c0.d(uVar));
                }
                if (z && l(20) && x(jsapiPermissionWrapperQ7, 91) && com.tencent.mm.plugin.webview.stub.a.a(c()) && m(20)) {
                    com.tencent.mm.pluginsdk.model.m0 m0Var2 = new com.tencent.mm.pluginsdk.model.m0("web_share_to_qq");
                    m0Var2.f179079e = !e0(jsapiPermissionWrapperQ7, 91);
                    m0Var2.f179078d = Integer.valueOf(R.raw.bottomsheet_icon_qq);
                    m0Var2.f179076b = c().getString(R.string.obi);
                    m0Var2.f179080f = new com.tencent.mm.pluginsdk.model.l0() { // from class: com.tencent.mm.plugin.webview.ui.tools.a6$$b
                        @Override // com.tencent.mm.pluginsdk.model.l0
                        public final void a(Context context) {
                            this.f173862a.S();
                        }
                    };
                    com.tencent.mm.pluginsdk.ui.otherway.t tVar2 = (com.tencent.mm.pluginsdk.ui.otherway.t) this.B;
                    tVar2.getClass();
                    com.tencent.mm.pluginsdk.ui.otherway.u uVar2 = new com.tencent.mm.pluginsdk.ui.otherway.u();
                    uVar2.f180581g = m0Var2;
                    tVar2.a(ph5.c0.d(uVar2));
                }
                ((com.tencent.mm.pluginsdk.ui.otherway.t) this.B).d(this.f173835J);
                return;
            }
        }
        ra1.p pVar = (ra1.p) m4Var;
        if (!pVar.Ca(this.f173835J, this.P)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "enhanceBottomSheet, not need enhance", null);
            return;
        }
        try {
            JsapiPermissionWrapper jsapiPermissionWrapperQ72 = c().q7();
            if (!this.f173849o && c().j7() != 16 && l(7) && x(jsapiPermissionWrapperQ72, 45) && m(7) && !e0(jsapiPermissionWrapperQ72, 45)) {
                if (!this.N.booleanValue()) {
                    z = true;
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewMenuHelper", "canShowOpenMaterials fail since " + e16, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "enhanceBottomSheet, canShowOpenMaterials: " + z, null);
        ra1.z0 z0Var = this.Q;
        if (z0Var != null) {
            z0Var.n(z ? ra1.y0.ENABLE : ra1.y0.HIDE);
            return;
        }
        if (z) {
            this.Q = pVar.da(ta1.g.WEB_VIEW, webViewUIC, this.f173835J, this.P, null, null);
            h7 h7Var = this.R;
            if (h7Var == null) {
                h7Var = new h7(this);
                this.R = h7Var;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "keepMyself#OpenMaterialReleaser, isKept: " + h7Var.f174759d, null);
            if (h7Var.f174759d) {
                return;
            }
            webViewUIC.keep(h7Var);
            h7Var.f174759d = true;
        }
    }

    public final void q(List list) {
        Exception e16;
        String displayName;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            com.tencent.mm.sdk.platformtools.u2 u2Var = this.f173838d;
            if (u2Var.get(str) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "find %s icon from cache ok", str);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewMenuHelper", "not found %s icon from cache, try to load", str);
                try {
                    String strP8 = c().C1.A.P8(str);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strP8)) {
                        HashMap map = z0.f177500a;
                        Bitmap bitmapA = vk4.z.f384099a.a(strP8);
                        if (bitmapA != null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "load ok, and cache it", null);
                            u2Var.put(str, bitmapA);
                        }
                    }
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewMenuHelper", "getheadimg, ex = " + e17.getMessage(), null);
                }
            }
            HashMap map2 = this.f173839e;
            if (map2.containsKey(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "find %s nick from cache ok", str);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewMenuHelper", "not found %s nick from cache, try to load", str);
                try {
                    displayName = c().C1.A.getDisplayName(str);
                } catch (Exception e18) {
                    e16 = e18;
                    displayName = null;
                }
                try {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "load nick ok", null);
                } catch (Exception e19) {
                    e16 = e19;
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewMenuHelper", "onAttach, ex = " + e16.getMessage(), null);
                    map2.put(str, displayName);
                }
                map2.put(str, displayName);
            }
        }
    }

    public void r() {
        if (c().f173806x0 != null) {
            c().f173806x0.S("fav");
            c().f173806x0.i("sendAppMessage", false);
            c().f173806x0.H(u(), 0);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("msg_talker", b().getStringExtra("msg_talker"));
        bundle.putLong("msg_id", b().getLongExtra("msg_id", Long.MIN_VALUE));
        bundle.putString("sns_local_id", b().getStringExtra("sns_local_id"));
        bundle.putInt("news_svr_id", b().getIntExtra("news_svr_id", 0));
        bundle.putString("news_svr_tweetid", b().getStringExtra("news_svr_tweetid"));
        bundle.putInt("message_index", b().getIntExtra("message_index", 0));
        bundle.putString("rawUrl", c().t7());
        if (!com.tencent.mm.sdk.platformtools.x8.K0(c().t7()) && c().t7().endsWith("#rd")) {
            String strSubstring = c().t7().substring(0, c().t7().length() - 3);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(c().C1.f171928y) && !c().C1.f171928y.startsWith(strSubstring)) {
                bundle.putString("rawUrl", c().C1.f171928y);
                bundle.putLong("msg_id", Long.MIN_VALUE);
            }
        } else if (!com.tencent.mm.sdk.platformtools.x8.K0(c().C1.f171928y) && !c().C1.f171928y.startsWith(c().t7())) {
            bundle.putString("rawUrl", c().C1.f171928y);
            bundle.putLong("msg_id", Long.MIN_VALUE);
        }
        Intent intentB = b();
        if (intentB != null) {
            bundle.putString("preChatName", intentB.getStringExtra("preChatName"));
            bundle.putInt("preMsgIndex", intentB.getIntExtra("preMsgIndex", 0));
            bundle.putString("prePublishId", intentB.getStringExtra("prePublishId"));
            bundle.putString("preUsername", intentB.getStringExtra("preUsername"));
        }
        try {
            com.tencent.mm.plugin.webview.stub.e eVarMe = c().C1.A.Me(bundle);
            if (eVarMe.X1()) {
                c().f173806x0.i("sendAppMessage", false);
                c().f173806x0.H(u(), 0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "on favorite simple url", null);
                return;
            }
            vz1.n3 n3Var = (vz1.n3) bv4.n0.c(vz1.n3.class);
            int ret = eVarMe.getRet();
            WebViewUI webViewUIC = c();
            com.tencent.mm.ui.widget.snackbar.g gVar = c().f173759f3;
            ((com.tencent.mm.pluginsdk.model.q1) n3Var).getClass();
            com.tencent.mm.plugin.fav.ui.o1.g(ret, 35, webViewUIC, gVar);
            if (eVarMe.getRet() == 0) {
                s(3, 1);
            } else {
                s(3, 2);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewMenuHelper", "edw, favoriteUrl fail, ex = " + e16.getMessage(), null);
        }
    }

    public void s(int i16, int i17) {
        String strB;
        String strI7 = c().i7(c().C1.f171928y);
        if (TextUtils.isEmpty(c().C1.f171928y) || TextUtils.isEmpty(strI7)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "stev appId is null or empty", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "stev appId %s", strI7);
        long jI1 = com.tencent.mm.sdk.platformtools.x8.i1();
        String str = c().C1.f171928y;
        String str2 = c().Q;
        try {
            strB = eo.r0.b(c().C1.f171928y, rv.f32703b);
        } catch (UnsupportedEncodingException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewMenuHelper", e16, "", new Object[0]);
            strB = "";
        }
        int iK0 = c().C1.k0(b().getStringExtra("geta8key_username"));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13377, Long.valueOf(jI1), strI7, strB, c().Q, Integer.valueOf(i16), Integer.valueOf(i17), 0, (iK0 == 7 || iK0 == 56) ? b().getStringExtra("geta8key_username") : "");
    }

    public void t(int i16, tw4.g4 g4Var) {
        if (this.f173849o || i16 == 16) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(g4Var.f367632d);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "filterMenu original size:" + arrayList.size(), null);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int itemId = ((MenuItem) it.next()).getItemId();
                if (!((HashSet) this.I).contains(Integer.valueOf(itemId))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "filterMenu removeItem:" + itemId, null);
                    g4Var.removeItem(itemId);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "filterMenu return size:" + g4Var.size(), null);
        }
    }

    public HashMap u() {
        if (!c().V2) {
            return null;
        }
        Intent intentB = b();
        String stringExtra = intentB.getStringExtra("share_report_pre_msg_url");
        String stringExtra2 = intentB.getStringExtra("share_report_pre_msg_title");
        String stringExtra3 = intentB.getStringExtra("share_report_pre_msg_icon_url");
        HashMap map = new HashMap();
        map.put("share_report_pre_msg_url", stringExtra);
        map.put("share_report_pre_msg_title", stringExtra2);
        map.put("share_report_pre_msg_desc", intentB.getStringExtra("share_report_pre_msg_desc"));
        map.put("share_report_pre_msg_icon_url", stringExtra3);
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int v() {
        if (c() == null || c().f173794t1 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewMenuHelper", "getShareFuncFlag params failed", null);
            return -1;
        }
        JsapiPermissionWrapper jsapiPermissionWrapperC = c().f173794t1.c();
        boolean zY = y(jsapiPermissionWrapperC, 21, 1);
        int i16 = zY;
        if (y(jsapiPermissionWrapperC, 23, 2)) {
            i16 = (zY ? 1 : 0) | 2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "getShareFuncFlag %d", Integer.valueOf(i16));
        return i16;
    }

    public void w() {
        this.F = true;
        Set set = this.H;
        ((HashSet) set).clear();
        if (c() instanceof GameWebViewUI) {
            ((HashSet) set).add(11);
            ((HashSet) set).add(28);
        } else {
            ((HashSet) set).add(7);
            ((HashSet) set).add(11);
            ((HashSet) set).add(28);
        }
    }

    public boolean x(JsapiPermissionWrapper jsapiPermissionWrapper, int i16) {
        if (jsapiPermissionWrapper == null) {
            return false;
        }
        int iD = jsapiPermissionWrapper.d(i16);
        return iD == 1 || iD == 10;
    }

    public boolean y(JsapiPermissionWrapper jsapiPermissionWrapper, int i16, int i17) {
        return jsapiPermissionWrapper != null && jsapiPermissionWrapper.d(i16) == 1 && m(i17);
    }

    public void z(String str, Intent intent) {
        Map map = this.f173836b;
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) ((HashMap) map).get(str);
        if (sparseBooleanArray == null) {
            sparseBooleanArray = new SparseBooleanArray();
            ((HashMap) map).put(str, sparseBooleanArray);
        }
        sparseBooleanArray.put(34, true);
        sparseBooleanArray.put(10, intent.getBooleanExtra("key_menu_hide_expose", false));
    }
}
