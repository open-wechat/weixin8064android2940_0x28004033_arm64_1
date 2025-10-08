package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class PreLoadWebViewUI extends WebViewUI implements ik4.b {
    public static final /* synthetic */ int C3 = 0;

    /* renamed from: q3, reason: collision with root package name */
    public boolean f174289q3;

    /* renamed from: r3, reason: collision with root package name */
    public String f174290r3;

    /* renamed from: s3, reason: collision with root package name */
    public String f174291s3;

    /* renamed from: t3, reason: collision with root package name */
    public gj4.p2 f174292t3;

    /* renamed from: u3, reason: collision with root package name */
    public ik4.x f174293u3;

    /* renamed from: v3, reason: collision with root package name */
    public List f174294v3;

    /* renamed from: w3, reason: collision with root package name */
    public boolean f174295w3;

    /* renamed from: x3, reason: collision with root package name */
    public int f174296x3 = 0;

    /* renamed from: y3, reason: collision with root package name */
    public String f174297y3 = null;

    /* renamed from: z3, reason: collision with root package name */
    public final ti4.r f174298z3 = new ti4.r(0);
    public final com.tencent.mm.plugin.webview.core.g3 A3 = new n4(this);
    public boolean B3 = false;

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean A7() {
        return !d9().isEmpty();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void E7(int i16, Bundle bundle) {
        if (i16 == 162) {
            String string = bundle.getString("bizKey");
            if (x8.K0(string)) {
                return;
            }
            com.tencent.mm.plugin.webview.ui.tools.floatball.k.f174155a.a(string, this.C1, this.f174293u3);
            this.f174297y3 = string;
            return;
        }
        if (i16 != 163) {
            return;
        }
        String string2 = bundle.getString("bizKey");
        if (x8.K0(string2)) {
            return;
        }
        com.tencent.mm.plugin.webview.ui.tools.floatball.k.f174155a.c(string2);
        this.f174297y3 = null;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void K7() {
        int intExtra = getIntent().getIntExtra("webview_bg_color_rsID", -1);
        if (intExtra == -1 || getContentView() == null) {
            this.f173760g.setBackgroundColor(getResources().getColor(R.color.aac));
            return;
        }
        setBackGroundColorResource(intExtra);
        getContentView().setBackgroundResource(intExtra);
        this.f173760g.setBackgroundColor(0);
        this.f173805x.setBackgroundResource(android.R.color.transparent);
        this.f173809y.setBackgroundResource(android.R.color.transparent);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.ui.widget.MMWebView T6() {
        /*
            r7 = this;
            java.lang.String r0 = r7.d9()
            boolean r1 = r0.isEmpty()
            java.lang.String r2 = "MicroMsg.WebSearch.PreLoadWebViewUI"
            r3 = 0
            if (r1 != 0) goto L68
            com.tencent.mm.plugin.webview.ui.tools.floatball.k r1 = com.tencent.mm.plugin.webview.ui.tools.floatball.k.f174155a
            com.tencent.mm.plugin.webview.core.c3 r1 = r1.b(r0)
            java.util.LinkedHashMap r4 = com.tencent.mm.plugin.webview.ui.tools.floatball.k.f174156b
            java.lang.Object r4 = r4.get(r0)
            java.lang.ref.SoftReference r4 = (java.lang.ref.SoftReference) r4
            if (r4 == 0) goto L2a
            java.lang.Object r4 = r4.get()
            oh5.o r4 = (oh5.o) r4
            if (r4 == 0) goto L2a
            java.lang.Object r4 = r4.f319916e
            ik4.x r4 = (ik4.x) r4
            goto L2b
        L2a:
            r4 = r3
        L2b:
            if (r1 == 0) goto L68
            if (r4 == 0) goto L68
            com.tencent.mm.ui.widget.MMWebView r1 = r1.f171880a
            if (r1 == 0) goto L68
            boolean r5 = r1.f197979x
            if (r5 != 0) goto L68
            java.lang.String r5 = "createWebView from cache Key=%s"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r0)
            android.view.ViewParent r0 = r1.getParent()
            if (r0 == 0) goto L4f
            android.view.ViewParent r0 = r1.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r0.removeView(r1)
        L4f:
            r1.f(r7)
            r1.onShow()
            com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView r1 = (com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView) r1
            r4.f381850a = r7
            r7.f174293u3 = r4
            rd5.u0 r0 = rd5.t0.f344539d
            com.tencent.mm.plugin.webview.ui.tools.fts.l4 r4 = new com.tencent.mm.plugin.webview.ui.tools.fts.l4
            r4.<init>(r7)
            rd5.t0 r0 = (rd5.t0) r0
            r0.B(r4)
            goto L69
        L68:
            r1 = r3
        L69:
            r0 = 0
            if (r1 != 0) goto Lc1
            android.content.Intent r4 = r7.getIntent()
            java.lang.String r5 = "ftspreloadScene"
            int r4 = r4.getIntExtra(r5, r0)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r6 = "createWebView start get preloaded webview preloadScene:%d"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r5)
            ik4.f0 r5 = ik4.f0.f270625a
            ik4.g0 r4 = r5.b(r4)
            if (r4 == 0) goto L91
            gj4.p2 r1 = r4.f270634e
            r7.f174292t3 = r1
            com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView r1 = r4.f270632c
        L91:
            if (r1 == 0) goto Lc1
            java.lang.String r5 = r1.toString()
            java.util.concurrent.atomic.AtomicBoolean r6 = r4.f270636g
            boolean r6 = r6.get()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            java.lang.String r6 = "use preloaded webview %s js ready:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r5)
            java.util.concurrent.atomic.AtomicBoolean r5 = r4.f270636g
            boolean r5 = r5.get()
            if (r5 == 0) goto Lb6
            r5 = 1
            r7.f174289q3 = r5
        Lb6:
            r1.f(r7)
            ik4.x r4 = r4.f270635f
            if (r4 == 0) goto Lc1
            r4.f381850a = r7
            r7.f174293u3 = r4
        Lc1:
            if (r1 != 0) goto Lee
            java.lang.String r1 = "no available preloaded webview"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)
            r7.f174289q3 = r0
            com.tencent.mm.plugin.webview.ui.tools.fts.m4 r1 = new com.tencent.mm.plugin.webview.ui.tools.fts.m4
            r1.<init>(r7, r7)
            kh4.h r0 = new kh4.h
            com.tencent.mm.protocal.JsapiPermissionWrapper r2 = com.tencent.mm.protocal.JsapiPermissionWrapper.f181713h
            java.lang.Class<com.tencent.mm.plugin.webview.stub.WebViewStubService> r3 = com.tencent.mm.plugin.webview.stub.WebViewStubService.class
            java.lang.String r4 = "webSearch"
            java.lang.String r5 = ""
            r0.<init>(r3, r4, r5, r2)
            gj4.m r0 = r0.a()
            ik4.x r2 = new ik4.x
            r2.<init>(r7, r0)
            r7.f174293u3 = r2
            java.lang.String r0 = "webSearchJSApi"
            r1.addJavascriptInterface(r2, r0)
        Lee:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI.T6():com.tencent.mm.ui.widget.MMWebView");
    }

    @Override // ik4.b
    public void U1() {
        if (this.f174289q3) {
            Z8();
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public com.tencent.mm.plugin.webview.core.c3 U6() {
        com.tencent.mm.plugin.webview.core.c3 c3VarU6;
        String strD9 = d9();
        if (strD9.isEmpty()) {
            c3VarU6 = null;
        } else {
            c3VarU6 = com.tencent.mm.plugin.webview.ui.tools.floatball.k.f174155a.b(strD9);
            if (c3VarU6 != null) {
                this.D1 = true;
            }
        }
        if (c3VarU6 == null) {
            c3VarU6 = super.U6();
        }
        c3VarU6.E(new o4(this));
        c3VarU6.F(this.A3);
        return c3VarU6;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean U8() {
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean Z7() {
        return this.f174289q3;
    }

    public void Z8() {
    }

    public Map a9() {
        Map mapI9 = i9();
        Map mapF9 = f9();
        if (mapF9 != null) {
            mapI9.putAll(mapF9);
        }
        if (this.f174289q3) {
            mapI9.put("isPreload", "1");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.PreLoadWebViewUI", "buildOnUiInitParams %s", mapI9.toString());
        return mapI9;
    }

    public void b9(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c9(runnable);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new q4(this, runnable));
    }

    public final void c9(Runnable runnable) {
        if (e9() != null && e9().f247431i && this.B3) {
            runnable.run();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.PreLoadWebViewUI", "jsapi not ready, waiting", null);
        if (this.f174294v3 == null) {
            this.f174294v3 = new ArrayList();
        }
        this.f174294v3.add(runnable);
    }

    public final String d9() {
        String str;
        com.tencent.mm.plugin.webview.ui.tools.floatball.k kVar = com.tencent.mm.plugin.webview.ui.tools.floatball.k.f174155a;
        if (!(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_search_minimize_keepalive_count, 0) > 0)) {
            return "";
        }
        String str2 = this.f174297y3;
        if (str2 != null && !str2.isEmpty()) {
            return this.f174297y3;
        }
        String stringExtra = getIntent().getStringExtra("fts_float_ball_key");
        if (stringExtra != null && !stringExtra.isEmpty()) {
            return stringExtra;
        }
        MultiTaskInfo multiTaskInfo = (MultiTaskInfo) getIntent().getParcelableExtra("fts_multi_task_info");
        return (multiTaskInfo == null || (str = multiTaskInfo.field_id) == null || str.isEmpty()) ? "" : multiTaskInfo.field_id;
    }

    public gj4.m e9() {
        return this.f173806x0;
    }

    public Map f9() {
        return null;
    }

    public void g9() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.PreLoadWebViewUI", "onJsReady", null);
        this.B3 = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.PreLoadWebViewUI", "sendOnUIInit isPreload:%s", Boolean.valueOf(this.f174289q3));
        b9(new p4(this));
        List list = this.f174294v3;
        if (list == null || ((ArrayList) list).isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f174294v3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.PreLoadWebViewUI", "jsapi ready callback, running jsapi count %d", Integer.valueOf(arrayList.size()));
        ((ArrayList) this.f174294v3).clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Runnable runnable = (Runnable) it.next();
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @Override // vh4.c
    public BaseWebSearchWebView getWebView() {
        return (BaseWebSearchWebView) this.f173760g;
    }

    public void h9() {
    }

    public Map i9() {
        String strT7 = t7();
        if (TextUtils.isEmpty(strT7)) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        Uri uri = Uri.parse(strT7);
        for (String str : uri.getQueryParameterNames()) {
            map.put(str, uri.getQueryParameter(str));
        }
        return map;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void l8(Bundle bundle) {
        super.l8(bundle);
        String stringExtra = getIntent().getStringExtra("forceUseThemeMode");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (stringExtra.equals("forceUseDarkMode")) {
            this.f174296x3 = 1;
        } else if (stringExtra.equals("forceUseLightMode")) {
            this.f174296x3 = 2;
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("sessionId");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f174290r3 = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("subSessionId");
        String str = this.f174290r3;
        if (stringExtra2 == null) {
            stringExtra2 = str;
        }
        this.f174291s3 = stringExtra2;
        this.f174295w3 = getIntent().getBooleanExtra("key_back_and_clear_query", false);
        this.f174293u3.k(a9());
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        String strD9 = d9();
        if (this.B3 && !strD9.isEmpty()) {
            MMWebView mMWebView = this.f173760g;
            if (mMWebView == null || mMWebView.getParent() == null || this.f173760g.getActivityContextIfHas() != this) {
                Object[] objArr = new Object[1];
                objArr[0] = Boolean.valueOf(this.f173760g == null);
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebSearch.PreLoadWebViewUI", "wv has no parent, %b", objArr);
            } else {
                if (this.f173807x1.c()) {
                    this.f173807x1.a(true);
                }
                this.f173760g.onHide();
                ((ViewGroup) this.f173760g.getParent()).removeView(this.f173760g);
                this.f173760g.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
            }
            gj4.m mVar = this.f173806x0;
            if (mVar != null) {
                mVar.y0(true);
            }
            com.tencent.mm.plugin.webview.ui.tools.floatball.k.f174155a.a(strD9, this.C1, this.f174293u3);
        }
        this.C1.N0(this.A3);
        super.onDestroy();
    }

    @Override // android.view.Window.Callback
    public void onPointerCaptureChanged(boolean z16) {
        super.onPointerCaptureChanged(z16);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public gj4.p2 p7() {
        return this.f174292t3;
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(jk4.o0.class);
        hashSet.add(jk4.u0.class);
    }
}
