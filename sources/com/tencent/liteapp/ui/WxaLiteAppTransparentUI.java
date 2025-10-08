package com.tencent.liteapp.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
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
public class WxaLiteAppTransparentUI extends WxaLiteAppTransparentBaseUI implements a, LiteAppCenter.ILiteAppUICallback {

    /* renamed from: p0 */
    public static final /* synthetic */ int f27605p0 = 0;
    public LiteAppCenter.LVUICallback L;
    public WxaLiteAppStartReport M;
    public Handler P;
    public LiteAppCenter.PageConfig S;
    public tc.j T;
    public String U;
    public String[] V;
    public String[] W;
    public tc.h X;

    /* renamed from: p */
    public FrameLayout f27608p;

    /* renamed from: o */
    public long f27607o = 0;

    /* renamed from: q */
    public int f27609q = -1;

    /* renamed from: r */
    public int f27610r = -1;

    /* renamed from: s */
    public int f27611s = -1;

    /* renamed from: t */
    public boolean f27612t = false;

    /* renamed from: u */
    public String f27613u = "";

    /* renamed from: v */
    public String f27614v = "";

    /* renamed from: w */
    public String f27615w = "";

    /* renamed from: x */
    public long f27616x = 0;

    /* renamed from: y */
    public long f27617y = -1;

    /* renamed from: z */
    public long f27618z = -1;
    public float A = 1.0f;
    public int B = -1;
    public int C = 0;
    public int D = 0;
    public int E = 0;
    public int F = 0;
    public String G = "";
    public boolean H = false;
    public boolean I = true;

    /* renamed from: J */
    public boolean f27606J = true;
    public boolean K = false;
    public boolean N = false;
    public int Q = 0;
    public boolean R = false;
    public final tc.g Y = new j0(this);
    public long Z = -1;

    public static void H6(WxaLiteAppTransparentUI wxaLiteAppTransparentUI, String str) throws JSONException {
        wxaLiteAppTransparentUI.getClass();
        try {
            if (LiteAppCenter.mCallback != null) {
                String stringExtra = wxaLiteAppTransparentUI.getIntent().getStringExtra(WxaLiteAppInfo.KEY_PAGE);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appId", wxaLiteAppTransparentUI.f27613u);
                jSONObject.put("appUuid", String.valueOf(wxaLiteAppTransparentUI.f27607o));
                jSONObject.put(WxaLiteAppInfo.KEY_PAGE, stringExtra);
                jSONObject.put("query", wxaLiteAppTransparentUI.f27614v);
                LiteAppCenter.mCallback.dataReporting(str, jSONObject.toString(), wxaLiteAppTransparentUI.f27613u);
            }
        } catch (JSONException e16) {
            rc.c.b("WxaLiteApp.WxaLiteAppTransparentUI", e16.toString(), new Object[0]);
        }
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI
    public View F6() {
        View viewF6 = super.F6();
        tc.f fVar = new tc.f(this, viewF6);
        this.f27608p = fVar;
        fVar.addView(viewF6, 0, new ViewGroup.LayoutParams(-1, -1));
        return this.f27608p;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean I6() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteapp.ui.WxaLiteAppTransparentUI.I6():boolean");
    }

    public final void J6(WxaLiteAppStartReport wxaLiteAppStartReport) {
        if (this.N) {
            return;
        }
        this.N = true;
        LiteAppReporter liteAppReporter = wxaLiteAppStartReport.I;
        if (liteAppReporter != null) {
            WxaLiteAppStartReport.a(liteAppReporter, wxaLiteAppStartReport);
        }
        try {
            String strB = wxaLiteAppStartReport.b();
            rc.c.c("WxaLiteApp.WxaLiteAppTransparentUI", "reportStartLiteApp %s", strB);
            LiteAppCenter.IWxaLiteAppCallback iWxaLiteAppCallback = LiteAppCenter.mCallback;
            if (iWxaLiteAppCallback != null) {
                iWxaLiteAppCallback.dataReporting("startLiteAppTimeLine", strB, this.f27613u);
            }
        } catch (Exception e16) {
            rc.c.b("WxaLiteApp.WxaLiteAppTransparentUI", e16.toString(), new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K6(boolean r30, boolean r31) throws java.lang.IllegalAccessException, android.content.res.Resources.NotFoundException, java.lang.InstantiationException, java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 521
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteapp.ui.WxaLiteAppTransparentUI.K6(boolean, boolean):void");
    }

    public final void L6(int i16) {
        this.f27609q = i16;
        rc.c.c("WxaLiteApp.WxaLiteAppTransparentUI", "setWindowFlags mFlags=%d mWindowFlags=%d", Integer.valueOf(i16), Integer.valueOf(this.f27610r));
        if (this.f27610r > 0) {
            getWindow().clearFlags(this.f27610r);
            this.f27610r = -1;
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

    public final void M6() {
        if (this.f27608p != null) {
            rc.c.c("WxaLiteApp.WxaLiteAppTransparentUI", "addOnGlobalLayoutListener activityId=%d", Long.valueOf(this.f27618z));
            this.f27608p.getViewTreeObserver().addOnGlobalLayoutListener(new m0(this, new WeakReference(this)));
        }
    }

    @Override // uf5.l
    public boolean a0(Runnable runnable) {
        if (this.Q == 0) {
            return false;
        }
        return LiteAppCenter.keepAlive(this.f27613u + "_" + this.f27615w + "_" + this.f27614v, this.f27604n, this.f27607o, this.Q, runnable, 0);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void callDynamicModule(Method method, ic.c cVar, Object[] objArr) {
        runOnUiThread(new f0(this, method, cVar, objArr));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void closeWindow(Intent intent) {
        new Handler(getMainLooper()).post(new g0(this, intent));
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public long getAppUuid() {
        return this.f27607o;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public Context getCurrentContext() {
        return this;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public long getDataUuid() {
        return this.Z;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public Bundle getExtraData() {
        if (getIntent().hasExtra(WxaLiteAppInfo.KEY_EXTRA_DATA)) {
            return getIntent().getBundleExtra(WxaLiteAppInfo.KEY_EXTRA_DATA);
        }
        return null;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, sf5.b
    /* renamed from: getFlutterEngineId */
    public int getF27495f() {
        return this.f27604n;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, sf5.b
    public String getFlutterViewId() {
        rc.c.a("WxaLiteApp.WxaLiteAppTransparentUI", "getFlutterViewId %s", Long.valueOf(this.f27618z));
        return String.valueOf(this.f27618z);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, sf5.b
    public String getFlutterViewName() {
        return String.valueOf(this.f27617y);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, sf5.b
    /* renamed from: getFlutterViewParams */
    public Map getD() {
        if (this.f27603m == null) {
            super.getD();
            return null;
        }
        HashMap map = new HashMap();
        map.put("activityId", Long.valueOf(this.f27603m.appUuid));
        map.put("appId", this.f27603m.appId);
        map.put("appPtr", Long.valueOf(this.f27603m.appPtr));
        map.put("pageViewId", Long.valueOf(this.f27603m.pageId));
        map.put("basePath", this.f27603m.basePath);
        map.put("pageRenderPtr", Long.valueOf(this.f27603m.renderId));
        map.put("flags", Integer.valueOf(this.f27603m.flags));
        map.put(oa.b.SUCCESS, Integer.valueOf(this.f27603m.success));
        map.put("startTime", Long.valueOf(System.currentTimeMillis()));
        return map;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public LiteAppCenter.SystemInfo getSystemInfo() {
        LiteAppCenter.SystemInfo systemInfo = LiteAppCenter.mCallback.getSystemInfo();
        systemInfo.appId = this.f27613u;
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
        rc.c.c("WxaLiteApp.WxaLiteAppTransparentUI", "openWebView", new Object[0]);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public boolean hasCutOut() {
        return yq.u.e(this, false);
    }

    @Override // com.tencent.liteapp.ui.a
    public void hideKeyboard() {
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.f27608p.getWindowToken(), 0);
    }

    @Override // com.tencent.liteapp.ui.a
    public void i() {
        L6(this.f27611s);
    }

    @Override // com.tencent.liteapp.ui.a
    public void l3(boolean z16) {
    }

    @Override // com.tencent.liteapp.ui.a, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void navigateBack(boolean z16) {
        new Handler(getMainLooper()).post(new q0(this, z16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckBaseLibSumFail(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rc.c.b("WxaLiteApp.WxaLiteAppTransparentUI", "Check BaseLib Sum Fail, appId: %s, path: %s", str, (String) it.next());
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckSumFail(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rc.c.b("WxaLiteApp.WxaLiteAppTransparentUI", "Check Sum Fail, appId: %s, path: %s", str, (String) it.next());
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        rc.c.c("WxaLiteApp.WxaLiteAppTransparentUI", "configuration change h=%d w=%d", Integer.valueOf(configuration.screenHeightDp), Integer.valueOf(configuration.screenWidthDp));
        boolean zI6 = I6();
        if (zI6 != this.f27612t) {
            rc.c.c("WxaLiteApp.WxaLiteAppTransparentUI", "DarkMode change %b", Boolean.valueOf(zI6));
            this.f27612t = zI6;
            LiteAppCenter.updateDarkMode(zI6);
        }
        int i16 = configuration.orientation;
        if (i16 == 2 && !this.H) {
            this.H = true;
            G6();
            int i17 = this.f27609q;
            if (i17 == 5 || i17 == 7) {
                return;
            }
            getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() | 4100);
            return;
        }
        if (i16 == 1 && this.H) {
            this.H = false;
            G6();
            int i18 = this.f27609q;
            if (i18 == 5 || i18 == 7) {
                return;
            }
            getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() & (-4101));
            return;
        }
        float f16 = configuration.fontScale;
        if (f16 == this.A || !LiteAppCenter.fontScaleFollowSystem) {
            return;
        }
        rc.c.c("WxaLiteApp.WxaLiteAppTransparentUI", "fontScale change %b", Float.valueOf(f16));
        float f17 = configuration.fontScale;
        this.A = f17;
        LiteAppCenter.updateFontScale(f17);
    }

    /* JADX WARN: Removed duplicated region for block: B:209:0x01b1  */
    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r33) {
        /*
            Method dump skipped, instructions count: 1063
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteapp.ui.WxaLiteAppTransparentUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCreateLitePageViewFinish(LiteAppCenter.PageInfo pageInfo) throws IllegalAccessException, Resources.NotFoundException, InstantiationException, NumberFormatException, ClassNotFoundException {
        int i16;
        rc.c.c("WxaLiteApp.WxaLiteAppTransparentUI", "onCreateLitePageViewFinish appUuid: " + this.f27607o, new Object[0]);
        this.f27603m = pageInfo;
        this.P.removeMessages(1);
        WxaLiteAppStartReport wxaLiteAppStartReport = this.M;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WxaLiteAppStartReport wxaLiteAppStartReport2 = this.M;
        wxaLiteAppStartReport.E = jCurrentTimeMillis - wxaLiteAppStartReport2.D;
        wxaLiteAppStartReport2.C = pageInfo.success;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        WxaLiteAppStartReport wxaLiteAppStartReport3 = this.M;
        wxaLiteAppStartReport2.F = jCurrentTimeMillis2 - wxaLiteAppStartReport3.f27529i;
        wxaLiteAppStartReport3.f27543z = pageInfo.isPreload;
        if (wxaLiteAppStartReport3.G != 0) {
            J6(wxaLiteAppStartReport3);
        }
        Map d16 = getD();
        if (d16 != null) {
            HashMap map = (HashMap) d16;
            if (map.containsKey("appId")) {
                String strValueOf = String.valueOf(map.get("appId"));
                if (!TextUtils.isEmpty(strValueOf) && !strValueOf.equals("null")) {
                    this.f27613u = strValueOf;
                }
            }
            if (map.containsKey("appPtr")) {
                this.f27616x = Long.valueOf(map.get("appPtr").toString()).longValue();
            }
            if (map.containsKey("pageViewId")) {
                this.f27617y = Long.valueOf(map.get("pageViewId").toString()).longValue();
            }
            if (map.containsKey("activityId")) {
                this.f27618z = Long.valueOf(map.get("activityId").toString()).longValue();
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
                this.f27609q = i16;
            } else {
                i16 = -1;
                this.f27609q = i16;
            }
        }
        setFlags(pageInfo.flags);
        K6(false, false);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        tc.g gVar;
        tc.h hVar = this.X;
        if (hVar != null && (gVar = this.Y) != null) {
            hVar.f363429f.remove(gVar);
        }
        Handler handler = this.P;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        super.onDestroy();
        LiteAppCenter.unsetUICallback(this.f27607o, this.L);
        LiteAppCenter.unsetReporter(this.f27607o);
        sc.d.f354658b.a().c(this.f27613u);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        if (this.Q > 0 && isFinishing()) {
            LiteAppCenter.willPopApp(this.f27613u, this.f27607o, true);
        }
        G6();
        super.onPause();
        if (this.K) {
            getWindow().clearFlags(128);
        }
        tc.j jVar = this.T;
        if (jVar != null) {
            jVar.f363435e.disable();
            jVar.f363434d = null;
            this.T = null;
        }
        LiteAppCenter.unRegisterAudioBroadCaseReceiver(this);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        G6();
        rc.c.c("WxaLiteApp.WxaLiteAppTransparentUI", "TimeRecord startLiteApp %s %d", this.f27613u, Long.valueOf(vf5.b.f381472a.a("startLiteApp" + this.f27613u)));
        super.onResume();
        if (this.K) {
            getWindow().addFlags(128);
        }
        if (this.T == null) {
            this.T = new tc.j(getCurrentContext(), 2);
        }
        LiteAppCenter.registerAudioBroadCaseReceiver(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        String str = this.f27614v;
        if (str != null && str.length() <= 307200) {
            bundle.putString("queryParam", this.f27614v);
        }
        if (!this.G.isEmpty() && this.G.length() <= 307200) {
            bundle.putString("referrerInfo", this.G);
        }
        Object[] objArr = new Object[3];
        String str2 = this.f27614v;
        objArr[0] = str2;
        objArr[1] = Integer.valueOf(str2 != null ? str2.length() : 0);
        objArr[2] = bundle.toString();
        rc.c.c("WxaLiteApp.WxaLiteAppTransparentUI", "onSaveInstanceState query:%s len:%d bundle:%s", objArr);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onShowPageTimeStamp(long j16, LiteAppCenter.PageShowInfo pageShowInfo) {
        WxaLiteAppStartReport wxaLiteAppStartReport = this.M;
        if (wxaLiteAppStartReport == null) {
            rc.c.e("WxaLiteApp.WxaLiteAppTransparentUI", "onShowPageTimeStamp reportStartLiteApp fail. report is null.", new Object[0]);
            return;
        }
        wxaLiteAppStartReport.H = pageShowInfo;
        wxaLiteAppStartReport.G = pageShowInfo.timestamp - wxaLiteAppStartReport.f27529i;
        if (wxaLiteAppStartReport.F != 0) {
            J6(wxaLiteAppStartReport);
        }
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            L6(this.f27609q);
        }
    }

    @Override // com.tencent.liteapp.ui.a
    public void r6() {
        rc.c.c("WxaLiteApp.WxaLiteAppTransparentUI", "openApp appUuid: " + this.f27607o, new Object[0]);
        this.P.removeMessages(2);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void releaseKeepAlive() {
        this.Q = 0;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void rightGestureEvent(String str, boolean z16) throws JSONException {
        String str2 = z16 ? "gesture" : "backpress";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_REASON, str2);
        } catch (JSONException unused) {
        }
        LiteAppCenter.publishGlobalEvent(this.f27607o, Integer.parseInt(str), "app.rightGesture", jSONObject);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setFlags(int i16) {
        rc.c.c("WxaLiteApp.WxaLiteAppTransparentUI", "setFlags %d old=%d", Integer.valueOf(i16), Integer.valueOf(this.f27609q));
        if (this.f27609q == i16) {
            return;
        }
        runOnUiThread(new n0(this, i16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setForbidRightGestureEnable(boolean z16) {
        HashMap map = new HashMap();
        map.put("activityId", String.valueOf(this.f27618z));
        map.put("enable", Boolean.valueOf(z16));
        new Handler(getMainLooper()).post(new h0(this, map));
    }

    @Override // com.tencent.liteapp.ui.a
    public void setIsPopGestureEnabled(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setKeepScreenOn(boolean z16) {
        runOnUiThread(new d0(this, z16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setPageOrientation(int i16) {
        runOnUiThread(new o0(this, i16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setScreenshotEnabled(boolean z16) {
        runOnUiThread(new e0(this, z16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setStatusBarHidden(boolean z16) {
        int i16 = this.f27609q;
        if (i16 == 5 || i16 == 7) {
            return;
        }
        int i17 = z16 ? 5892 : 1792;
        if (getWindow() == null || getWindow().getDecorView() == null) {
            return;
        }
        runOnUiThread(new i0(this, i17));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void showPage(LiteAppCenter.PageInfo pageInfo) {
        this.f27603m = pageInfo;
        this.f27617y = pageInfo.pageId;
        runOnUiThread(new p0(this, pageInfo));
    }

    @Override // com.tencent.liteapp.ui.a
    public void v() {
        this.f27611s = this.f27609q;
        L6(7);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void vibrateLong(long j16) {
        runOnUiThread(new r0(this, j16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void vibrateShort(long j16, int i16) {
        runOnUiThread(new c0(this, j16, i16));
    }
}
