package com.tencent.liteapp.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class WxaLiteAppUI extends WxaLiteAppBaseUI implements a, LiteAppCenter.ILiteAppUICallback {

    /* renamed from: y1 */
    public static LiteAppReporter f27619y1;
    public WxaLiteAppStartReport U;
    public Handler W;
    public LiteAppCenter.LVUICallback X;

    /* renamed from: p1 */
    public String f27623p1;

    /* renamed from: q1 */
    public String[] f27625q1;

    /* renamed from: r */
    public FrameLayout f27626r;

    /* renamed from: r1 */
    public String[] f27627r1;

    /* renamed from: v1 */
    public tc.h f27635v1;

    /* renamed from: x0 */
    public LiteAppCenter.PageConfig f27639x0;

    /* renamed from: y0 */
    public tc.j f27642y0;

    /* renamed from: q */
    public long f27624q = 0;

    /* renamed from: s */
    public int f27628s = -1;

    /* renamed from: t */
    public int f27630t = -1;

    /* renamed from: u */
    public int f27632u = -1;

    /* renamed from: v */
    public boolean f27634v = false;

    /* renamed from: w */
    public String f27636w = "";

    /* renamed from: x */
    public String f27638x = "";

    /* renamed from: y */
    public String f27641y = "";

    /* renamed from: z */
    public long f27643z = 0;
    public long A = -1;
    public long B = -1;
    public float C = 1.0f;
    public int D = -1;
    public int E = 0;
    public int F = 0;
    public int G = 0;
    public int H = 0;
    public boolean I = true;

    /* renamed from: J */
    public String f27620J = "";
    public int K = -1;
    public int L = R.anim.cc;
    public int M = -1;
    public int N = R.anim.e4;
    public boolean P = false;
    public boolean Q = true;
    public boolean R = true;
    public boolean S = false;
    public boolean T = false;
    public boolean V = false;
    public int Y = 0;
    public boolean Z = false;

    /* renamed from: p0 */
    public int f27622p0 = 0;

    /* renamed from: l1 */
    public ImageView f27621l1 = null;

    /* renamed from: s1 */
    public ImageView f27629s1 = null;

    /* renamed from: t1 */
    public Bitmap f27631t1 = null;

    /* renamed from: u1 */
    public boolean f27633u1 = false;

    /* renamed from: w1 */
    public final tc.g f27637w1 = new c1(this);

    /* renamed from: x1 */
    public long f27640x1 = -1;

    public static void K6(WxaLiteAppUI wxaLiteAppUI, String str) throws JSONException {
        wxaLiteAppUI.getClass();
        try {
            if (LiteAppCenter.mCallback != null) {
                String stringExtra = wxaLiteAppUI.getIntent().getStringExtra(WxaLiteAppInfo.KEY_PAGE);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appId", wxaLiteAppUI.f27636w);
                jSONObject.put("appUuid", String.valueOf(wxaLiteAppUI.f27624q));
                jSONObject.put(WxaLiteAppInfo.KEY_PAGE, stringExtra);
                jSONObject.put("query", wxaLiteAppUI.f27638x);
                LiteAppCenter.mCallback.dataReporting(str, jSONObject.toString(), wxaLiteAppUI.f27636w);
            }
        } catch (JSONException e16) {
            rc.c.b("WxaLiteApp.WxaLiteAppUI", e16.toString(), new Object[0]);
        }
    }

    private void P6(WxaLiteAppStartReport wxaLiteAppStartReport) {
        if (this.V) {
            return;
        }
        this.V = true;
        LiteAppReporter liteAppReporter = wxaLiteAppStartReport.I;
        if (liteAppReporter != null) {
            WxaLiteAppStartReport.a(liteAppReporter, wxaLiteAppStartReport);
        }
        try {
            String strB = wxaLiteAppStartReport.b();
            rc.c.c("WxaLiteApp.WxaLiteAppUI", "reportStartLiteApp %s", strB);
            LiteAppCenter.IWxaLiteAppCallback iWxaLiteAppCallback = LiteAppCenter.mCallback;
            if (iWxaLiteAppCallback != null) {
                iWxaLiteAppCallback.dataReporting("startLiteAppTimeLine", strB, this.f27636w);
            }
        } catch (Exception e16) {
            rc.c.b("WxaLiteApp.WxaLiteAppUI", e16.toString(), new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Q6(boolean r33, boolean r34) throws java.lang.IllegalAccessException, android.content.res.Resources.NotFoundException, java.lang.InstantiationException, java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 545
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteapp.ui.WxaLiteAppUI.Q6(boolean, boolean):void");
    }

    public void S6(int i16) {
        this.f27628s = i16;
        rc.c.c("WxaLiteApp.WxaLiteAppUI", "setWindowFlags mFlags=%d mWindowFlags=%d", Integer.valueOf(i16), Integer.valueOf(this.f27630t));
        if (this.f27630t > 0) {
            getWindow().clearFlags(this.f27630t);
            this.f27630t = -1;
        }
        int systemUiVisibility = getWindow().getDecorView().getSystemUiVisibility() | 1024 | 512 | 256;
        if (i16 == 5) {
            systemUiVisibility |= 4100;
        } else if (i16 == 7) {
            systemUiVisibility |= 4102;
        }
        if (getWindow() == null || getWindow().getDecorView() == null) {
            return;
        }
        getWindow().getDecorView().setSystemUiVisibility(systemUiVisibility);
    }

    public void T6() {
        if (this.f27626r != null) {
            rc.c.c("WxaLiteApp.WxaLiteAppUI", "addOnGlobalLayoutListener activityId=%d", Long.valueOf(this.B));
            this.f27626r.getViewTreeObserver().addOnGlobalLayoutListener(new f1(this, new WeakReference(this)));
        }
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseUI
    public View I6() {
        rc.c.c("WxaLiteApp.WxaLiteAppUI", "initView", new Object[0]);
        View viewI6 = super.I6();
        this.f27626r = new tc.f(this, viewI6);
        ImageView imageView = new ImageView(this);
        this.f27629s1 = imageView;
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f27629s1.setVisibility(8);
        this.f27629s1.setClickable(false);
        this.f27629s1.setFocusable(false);
        ViewGroup viewGroup = (ViewGroup) viewI6;
        viewGroup.addView(this.f27629s1, viewGroup.getChildCount());
        b1 b1Var = new b1(this);
        uf5.a aVar = this.f27556h;
        if (aVar != null) {
            aVar.f372724i = b1Var;
        }
        this.f27626r.addView(viewI6, 0, new ViewGroup.LayoutParams(-1, -1));
        return this.f27626r;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean O6() {
        /*
            r4 = this;
            r4.getResources()
            java.lang.Boolean r0 = yq.u.f438431c
            r1 = 1
            if (r0 != 0) goto Lf
            java.lang.Boolean r0 = new java.lang.Boolean
            r0.<init>(r1)
            yq.u.f438431c = r0
        Lf:
            java.lang.Boolean r0 = yq.u.f438431c
            boolean r0 = r0.booleanValue()
            r2 = 0
            if (r0 == 0) goto L35
            java.lang.Boolean r0 = yq.u.f438436h
            if (r0 != 0) goto L20
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            yq.u.f438436h = r0
        L20:
            java.lang.Boolean r0 = yq.u.f438436h
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L2e
            boolean r0 = yq.u.h()
            if (r0 == 0) goto L35
        L2e:
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 26
            if (r0 < r3) goto L35
            goto L36
        L35:
            r1 = r2
        L36:
            if (r1 != 0) goto L3f
            boolean r0 = yq.u.g()
            if (r0 != 0) goto L3f
            goto L43
        L3f:
            boolean r2 = yq.u.f()
        L43:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteapp.ui.WxaLiteAppUI.O6():boolean");
    }

    public void R6(int i16) {
        this.Y = i16;
        rc.c.c("WxaLiteApp.WxaLiteAppUI", "setKeepAliveSeconds %d", Integer.valueOf(i16));
    }

    @Override // com.tencent.liteapp.ui.a
    public void V0() {
        ImageView imageView;
        if (this.f27639x0.backgroundImage == null || (imageView = this.f27621l1) == null) {
            return;
        }
        ((ViewGroup) imageView.getParent()).removeView(this.f27621l1);
        rc.c.c("WxaLiteApp.WxaLiteAppUI", "remove backgroundImage " + this.f27621l1, new Object[0]);
        this.f27621l1 = null;
    }

    @Override // uf5.l
    public boolean a0(Runnable runnable) {
        if (this.Y == 0) {
            return false;
        }
        return LiteAppCenter.keepAlive(this.f27636w + "_" + this.f27641y + "_" + this.f27638x, this.f27561p, this.f27624q, this.Y, runnable, this.f27622p0);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void callDynamicModule(Method method, ic.c cVar, Object[] objArr) {
        runOnUiThread(new y0(this, method, cVar, objArr));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void closeWindow(Intent intent) {
        new Handler(getMainLooper()).post(new z0(this, intent));
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        int i16 = this.M;
        if (i16 >= 0) {
            overridePendingTransition(this.N, i16);
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public long getAppUuid() {
        return this.f27624q;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public Context getCurrentContext() {
        return this;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public long getDataUuid() {
        return this.f27640x1;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public Bundle getExtraData() {
        if (getIntent().hasExtra(WxaLiteAppInfo.KEY_EXTRA_DATA)) {
            return getIntent().getBundleExtra(WxaLiteAppInfo.KEY_EXTRA_DATA);
        }
        return null;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseUI, sf5.b
    /* renamed from: getFlutterEngineId */
    public int getF27495f() {
        return this.f27561p;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseUI, sf5.b
    public String getFlutterViewId() {
        rc.c.a("WxaLiteApp.WxaLiteAppUI", "getFlutterViewId %s", Long.valueOf(this.B));
        return String.valueOf(this.B);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseUI, sf5.b
    public String getFlutterViewName() {
        return String.valueOf(this.A);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseUI, sf5.b
    /* renamed from: getFlutterViewParams */
    public Map getD() {
        if (this.f27560o == null) {
            super.getD();
            return null;
        }
        HashMap map = new HashMap();
        map.put("activityId", Long.valueOf(this.f27560o.appUuid));
        map.put("appId", this.f27560o.appId);
        map.put("appPtr", Long.valueOf(this.f27560o.appPtr));
        map.put("pageViewId", Long.valueOf(this.f27560o.pageId));
        map.put("basePath", this.f27560o.basePath);
        map.put("pageRenderPtr", Long.valueOf(this.f27560o.renderId));
        map.put("flags", Integer.valueOf(this.f27560o.flags));
        map.put(oa.b.SUCCESS, Integer.valueOf(this.f27560o.success));
        map.put("startTime", Long.valueOf(System.currentTimeMillis()));
        return map;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public LiteAppCenter.SystemInfo getSystemInfo() {
        LiteAppCenter.SystemInfo systemInfo = LiteAppCenter.mCallback.getSystemInfo();
        systemInfo.appId = this.f27636w;
        systemInfo.isHalfScreen = false;
        return systemInfo;
    }

    @Override // com.tencent.liteapp.ui.a
    /* renamed from: getWxaLiteAppActivity */
    public Activity getF27503q() {
        return this;
    }

    @Override // com.tencent.liteapp.ui.a
    public void h1(Map map) {
        rc.c.c("WxaLiteApp.WxaLiteAppUI", "openWebView", new Object[0]);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public boolean hasCutOut() {
        return yq.u.e(this, false);
    }

    @Override // com.tencent.liteapp.ui.a
    public void hideKeyboard() {
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.f27626r.getWindowToken(), 0);
    }

    @Override // com.tencent.liteapp.ui.a
    public void i() {
        S6(this.f27632u);
    }

    @Override // com.tencent.liteapp.ui.a
    public void l3(boolean z16) {
    }

    @Override // com.tencent.liteapp.ui.a, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void navigateBack(boolean z16) {
        new Handler(getMainLooper()).post(new j1(this, z16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckBaseLibSumFail(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rc.c.b("WxaLiteApp.WxaLiteAppUI", "Check BaseLib Sum Fail, appId: %s, path: %s", str, (String) it.next());
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckSumFail(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rc.c.b("WxaLiteApp.WxaLiteAppUI", "Check Sum Fail, appId: %s, path: %s", str, (String) it.next());
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        boolean zO6 = O6();
        if (zO6 != this.f27634v) {
            rc.c.c("WxaLiteApp.WxaLiteAppUI", "DarkMode change %b", Boolean.valueOf(zO6));
            this.f27634v = zO6;
            LiteAppCenter.updateDarkMode(zO6);
        }
        int i16 = configuration.orientation;
        if (i16 == 2 && !this.P) {
            this.P = true;
            J6();
            int i17 = this.f27628s;
            if (i17 == 5 || i17 == 7) {
                return;
            }
            getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() | 4100);
            return;
        }
        if (i16 == 1 && this.P) {
            this.P = false;
            J6();
            int i18 = this.f27628s;
            if (i18 == 5 || i18 == 7) {
                return;
            }
            getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() & (-4101));
            return;
        }
        float f16 = configuration.fontScale;
        if (f16 == this.C || !LiteAppCenter.fontScaleFollowSystem) {
            return;
        }
        rc.c.c("WxaLiteApp.WxaLiteAppUI", "fontScale change %b", Float.valueOf(f16));
        float f17 = configuration.fontScale;
        this.C = f17;
        LiteAppCenter.updateFontScale(f17);
    }

    /* JADX WARN: Removed duplicated region for block: B:259:0x02a0  */
    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r35) {
        /*
            Method dump skipped, instructions count: 1610
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteapp.ui.WxaLiteAppUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCreateLitePageViewFinish(LiteAppCenter.PageInfo pageInfo) throws IllegalAccessException, Resources.NotFoundException, InstantiationException, NumberFormatException, ClassNotFoundException {
        int i16;
        rc.c.c("WxaLiteApp.WxaLiteAppUI", "onCreateLitePageViewFinish appUuid: " + this.f27624q, new Object[0]);
        this.f27560o = pageInfo;
        this.W.removeMessages(1);
        WxaLiteAppStartReport wxaLiteAppStartReport = this.U;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WxaLiteAppStartReport wxaLiteAppStartReport2 = this.U;
        wxaLiteAppStartReport.E = jCurrentTimeMillis - wxaLiteAppStartReport2.D;
        wxaLiteAppStartReport2.C = pageInfo.success;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        WxaLiteAppStartReport wxaLiteAppStartReport3 = this.U;
        wxaLiteAppStartReport2.F = jCurrentTimeMillis2 - wxaLiteAppStartReport3.f27529i;
        wxaLiteAppStartReport3.f27543z = pageInfo.isPreload;
        if (wxaLiteAppStartReport3.G != 0) {
            P6(wxaLiteAppStartReport3);
        }
        Map d16 = getD();
        if (d16 != null) {
            HashMap map = (HashMap) d16;
            if (map.containsKey("appId")) {
                String strValueOf = String.valueOf(map.get("appId"));
                if (!TextUtils.isEmpty(strValueOf) && !strValueOf.equals("null")) {
                    this.f27636w = strValueOf;
                }
            }
            if (map.containsKey("appPtr")) {
                this.f27643z = Long.valueOf(map.get("appPtr").toString()).longValue();
            }
            if (map.containsKey("pageViewId")) {
                this.A = Long.valueOf(map.get("pageViewId").toString()).longValue();
            }
            if (map.containsKey("activityId")) {
                this.B = Long.valueOf(map.get("activityId").toString()).longValue();
            }
            if (map.containsKey("pageRenderPtr")) {
                Long.valueOf(map.get("pageRenderPtr").toString()).longValue();
            }
            if (map.containsKey(oa.b.SUCCESS)) {
                Long.valueOf(map.get(oa.b.SUCCESS).toString()).longValue();
            }
        }
        if (d16 != null) {
            HashMap map2 = (HashMap) d16;
            if (map2.containsKey("flags")) {
                try {
                    i16 = Integer.parseInt(map2.get("flags").toString());
                } catch (Exception unused) {
                }
                this.f27628s = i16;
            } else {
                i16 = -1;
                this.f27628s = i16;
            }
        }
        setFlags(pageInfo.flags);
        Q6(false, false);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        tc.g gVar;
        tc.h hVar = this.f27635v1;
        if (hVar != null && (gVar = this.f27637w1) != null) {
            hVar.f363429f.remove(gVar);
        }
        Handler handler = this.W;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        super.onDestroy();
        LiteAppCenter.unsetUICallback(this.f27624q, this.X);
        LiteAppCenter.unsetReporter(this.f27624q);
        sc.d.f354658b.a().c(this.f27636w);
        ImageView imageView = this.f27629s1;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        Bitmap bitmap = this.f27631t1;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f27631t1.recycle();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        if (this.Y > 0 && isFinishing()) {
            LiteAppCenter.willPopApp(this.f27636w, this.f27624q, true);
        }
        J6();
        super.onPause();
        if (this.S) {
            getWindow().clearFlags(128);
        }
        tc.j jVar = this.f27642y0;
        if (jVar != null) {
            jVar.f363435e.disable();
            jVar.f363434d = null;
            this.f27642y0 = null;
        }
        LiteAppCenter.unRegisterAudioBroadCaseReceiver(this);
        new Handler().postDelayed(new Runnable() { // from class: com.tencent.liteapp.ui.WxaLiteAppUI$$a
            /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 247
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteapp.ui.WxaLiteAppUI$$a.run():void");
            }
        }, 60);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        J6();
        rc.c.c("WxaLiteApp.WxaLiteAppUI", "TimeRecord startLiteApp %s %d", this.f27636w, Long.valueOf(vf5.b.f381472a.a("startLiteApp" + this.f27636w)));
        super.onResume();
        if (this.S) {
            getWindow().addFlags(128);
        }
        new Handler().postDelayed(new WxaLiteAppUI$$b(this), 200);
        if (this.f27642y0 == null) {
            this.f27642y0 = new tc.j(getCurrentContext(), 2);
        }
        LiteAppCenter.registerAudioBroadCaseReceiver(this);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        String str = this.f27638x;
        if (str != null && str.length() <= 307200) {
            bundle.putString("queryParam", this.f27638x);
        }
        if (!this.f27620J.isEmpty() && this.f27620J.length() <= 307200) {
            bundle.putString("referrerInfo", this.f27620J);
        }
        Object[] objArr = new Object[3];
        String str2 = this.f27638x;
        objArr[0] = str2;
        objArr[1] = Integer.valueOf(str2 != null ? str2.length() : 0);
        objArr[2] = bundle.toString();
        rc.c.c("WxaLiteApp.WxaLiteAppUI", "onSaveInstanceState query:%s len:%d bundle:%s", objArr);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onShowPageTimeStamp(long j16, LiteAppCenter.PageShowInfo pageShowInfo) {
        WxaLiteAppStartReport wxaLiteAppStartReport = this.U;
        if (wxaLiteAppStartReport != null) {
            wxaLiteAppStartReport.H = pageShowInfo;
            wxaLiteAppStartReport.G = pageShowInfo.timestamp - wxaLiteAppStartReport.f27529i;
            if (wxaLiteAppStartReport.F != 0) {
                P6(wxaLiteAppStartReport);
            }
        } else {
            rc.c.e("WxaLiteApp.WxaLiteAppUI", "onShowPageTimeStamp reportStartLiteApp fail. report is null.", new Object[0]);
        }
        new Handler(Looper.getMainLooper()).postDelayed(new a1(this), 1000L);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            S6(this.f27628s);
        }
    }

    @Override // com.tencent.liteapp.ui.a
    public void r6() {
        rc.c.c("WxaLiteApp.WxaLiteAppUI", "openApp appUuid: " + this.f27624q, new Object[0]);
        this.W.removeMessages(2);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void releaseKeepAlive() {
        rc.c.c("WxaLiteApp.WxaLiteAppUI", "releaseKeepAlive", new Object[0]);
        this.Y = 0;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void rightGestureEvent(String str, boolean z16) throws JSONException {
        String str2 = z16 ? "gesture" : "backpress";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_REASON, str2);
        } catch (JSONException unused) {
        }
        LiteAppCenter.publishGlobalEvent(this.f27624q, Integer.parseInt(str), "app.rightGesture", jSONObject);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setFlags(int i16) {
        rc.c.c("WxaLiteApp.WxaLiteAppUI", "setFlags %d old=%d", Integer.valueOf(i16), Integer.valueOf(this.f27628s));
        if (this.f27628s == i16) {
            return;
        }
        runOnUiThread(new g1(this, i16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setForbidRightGestureEnable(boolean z16) {
        HashMap map = new HashMap();
        map.put("activityId", String.valueOf(this.B));
        map.put("enable", Boolean.valueOf(z16));
        new Handler(getMainLooper()).post(new k1(this, map));
        this.T = z16;
        this.f61854e.setForceDisEnable(z16);
    }

    @Override // com.tencent.liteapp.ui.a
    public void setIsPopGestureEnabled(boolean z16) {
        this.I = !z16;
        this.f61854e.setEnableGesture(!z16);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setKeepScreenOn(boolean z16) {
        runOnUiThread(new w0(this, z16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setPageOrientation(int i16) {
        runOnUiThread(new h1(this, i16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setScreenshotEnabled(boolean z16) {
        runOnUiThread(new x0(this, z16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setStatusBarHidden(boolean z16) {
        int i16 = this.f27628s;
        if (i16 == 5 || i16 == 7) {
            return;
        }
        int i17 = z16 ? 5892 : 1792;
        if (getWindow() == null || getWindow().getDecorView() == null) {
            return;
        }
        runOnUiThread(new t0(this, i17));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void showPage(LiteAppCenter.PageInfo pageInfo) {
        this.f27560o = pageInfo;
        this.A = pageInfo.pageId;
        runOnUiThread(new i1(this, pageInfo));
    }

    @Override // com.tencent.liteapp.ui.a
    public void v() {
        this.f27632u = this.f27628s;
        S6(7);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void vibrateLong(long j16) {
        runOnUiThread(new u0(this, j16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void vibrateShort(long j16, int i16) {
        runOnUiThread(new v0(this, j16, i16));
    }
}
