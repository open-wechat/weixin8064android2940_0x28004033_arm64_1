package com.tencent.liteapp.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class WxaLiteAppFragment extends WxaLiteAppBaseFragment implements LiteAppCenter.ILiteAppUICallback {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f27585J = 0;
    public String[] A;
    public String[] B;
    public LiteAppCenter.LVUICallback C;
    public WxaLiteAppStartReport F;
    public tc.h G;

    /* renamed from: q, reason: collision with root package name */
    public LiteAppCenter.PageInfo f27588q;

    /* renamed from: s, reason: collision with root package name */
    public FrameLayout f27590s;

    /* renamed from: z, reason: collision with root package name */
    public String f27597z;

    /* renamed from: o, reason: collision with root package name */
    public long f27586o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f27587p = -1;

    /* renamed from: r, reason: collision with root package name */
    public long f27589r = -1;

    /* renamed from: t, reason: collision with root package name */
    public boolean f27591t = false;

    /* renamed from: u, reason: collision with root package name */
    public float f27592u = 1.0f;

    /* renamed from: v, reason: collision with root package name */
    public boolean f27593v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f27594w = false;

    /* renamed from: x, reason: collision with root package name */
    public boolean f27595x = true;

    /* renamed from: y, reason: collision with root package name */
    public String f27596y = "";
    public LiteAppReporter D = null;
    public boolean E = false;
    public final tc.g H = new t(this);
    public long I = -1;

    public final void P(WxaLiteAppStartReport wxaLiteAppStartReport) {
        if (this.E) {
            return;
        }
        this.E = true;
        LiteAppReporter liteAppReporter = wxaLiteAppStartReport.I;
        if (liteAppReporter != null) {
            WxaLiteAppStartReport.a(liteAppReporter, wxaLiteAppStartReport);
        }
        try {
            String strB = wxaLiteAppStartReport.b();
            rc.c.c("WxaLiteAp.WxaLiteAppFragment", "reportStartLiteApp %s", strB);
            LiteAppCenter.IWxaLiteAppCallback iWxaLiteAppCallback = LiteAppCenter.mCallback;
            if (iWxaLiteAppCallback != null) {
                iWxaLiteAppCallback.dataReporting("startLiteAppTimeLine", strB, wxaLiteAppStartReport.f27524d);
            }
        } catch (Exception e16) {
            rc.c.b("WxaLiteAp.WxaLiteAppFragment", e16.toString(), new Object[0]);
        }
    }

    public final void S() {
        FrameLayout frameLayout = this.f27590s;
        Point pointC = yq.u.c(getContext());
        Context context = gc.c.f237189b;
        if (context == null) {
            kotlin.jvm.internal.o.o("appContext");
            throw null;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int measuredWidth = frameLayout.getMeasuredWidth();
        int measuredHeight = frameLayout.getMeasuredHeight();
        float f16 = displayMetrics.density;
        int iB = this.f27593v ? tc.n.b(getContext(), -1) : 0;
        LiteAppCenter.setDisplayParams(this.f27586o, measuredWidth / f16, measuredHeight / f16, pointC.x / f16, pointC.y / f16, displayMetrics.densityDpi, f16, (48 * f16) / f16, 0.0f, iB / f16);
        rc.c.c("WxaLiteAp.WxaLiteAppFragment", "updateLvCppDisplayParams SetDisplayParams w=%d h=%d screen=%d,%d densityDpi=%d density=%f navigationBarHeight=%d", Integer.valueOf(measuredWidth), Integer.valueOf(measuredHeight), Integer.valueOf(pointC.x), Integer.valueOf(pointC.y), Integer.valueOf(displayMetrics.densityDpi), Float.valueOf(displayMetrics.density), Integer.valueOf(iB));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void callDynamicModule(Method method, ic.c cVar, Object[] objArr) {
        new Handler(Looper.getMainLooper()).post(new a0(this, method, cVar, objArr));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void closeWindow(Intent intent) {
        androidx.activity.j activity = getActivity();
        if (activity instanceof LiteAppCenter.IFragmentCallback) {
            ((LiteAppCenter.IFragmentCallback) activity).closeWindow(intent);
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public long getAppUuid() {
        return this.f27586o;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public Context getCurrentContext() {
        return super.getContext();
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public long getDataUuid() {
        return this.I;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public Bundle getExtraData() {
        if (getActivity().getIntent().hasExtra(WxaLiteAppInfo.KEY_EXTRA_DATA)) {
            return getActivity().getIntent().getBundleExtra(WxaLiteAppInfo.KEY_EXTRA_DATA);
        }
        return null;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseFragment, sf5.b
    public int getFlutterEngineId() {
        return this.f27554n;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseFragment, sf5.b
    public String getFlutterViewId() {
        rc.c.a("WxaLiteAp.WxaLiteAppFragment", "getFlutterViewId %s", Long.valueOf(this.f27587p));
        return String.valueOf(this.f27587p);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseFragment, sf5.b
    public String getFlutterViewName() {
        return String.valueOf(this.f27589r);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseFragment, sf5.b
    public Map getFlutterViewParams() {
        if (this.f27588q == null) {
            super.getFlutterViewParams();
            return null;
        }
        HashMap map = new HashMap();
        map.put("activityId", Long.valueOf(this.f27588q.appUuid));
        map.put("appId", this.f27549f.appId);
        map.put("appPtr", Long.valueOf(this.f27588q.appPtr));
        map.put("pageViewId", Long.valueOf(this.f27588q.pageId));
        map.put("basePath", this.f27588q.basePath);
        map.put("pageRenderPtr", Long.valueOf(this.f27588q.renderId));
        map.put("flags", Integer.valueOf(this.f27588q.flags));
        map.put("startTime", Long.valueOf(System.currentTimeMillis()));
        return map;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public LiteAppCenter.SystemInfo getSystemInfo() {
        LiteAppCenter.SystemInfo systemInfo = LiteAppCenter.mCallback.getSystemInfo();
        systemInfo.appId = this.f27551h;
        systemInfo.isHalfScreen = true;
        return systemInfo;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public boolean hasCutOut() {
        return false;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void navigateBack(boolean z16) {
        new Handler(Looper.getMainLooper()).post(new x(this));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckBaseLibSumFail(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rc.c.b("WxaLiteAp.WxaLiteAppFragment", "Check BaseLib Sum Fail, appId: %s, path: %s", str, (String) it.next());
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckSumFail(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rc.c.b("WxaLiteAp.WxaLiteAppFragment", "Check Sum Fail, appId: %s, path: %s", str, (String) it.next());
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        boolean zIsCurrentDarkMode = LiteAppCenter.isCurrentDarkMode();
        if (zIsCurrentDarkMode != this.f27591t) {
            rc.c.c("WxaLiteAp.WxaLiteAppFragment", "DarkMode change %b", Boolean.valueOf(zIsCurrentDarkMode));
            this.f27591t = zIsCurrentDarkMode;
            LiteAppCenter.updateDarkMode(zIsCurrentDarkMode);
        }
        float f16 = configuration.fontScale;
        if (f16 == this.f27592u || !LiteAppCenter.fontScaleFollowSystem) {
            return;
        }
        rc.c.c("WxaLiteAp.WxaLiteAppFragment", "fontScale change %b", Float.valueOf(f16));
        float f17 = configuration.fontScale;
        this.f27592u = f17;
        LiteAppCenter.updateFontScale(f17);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        if (getArguments().containsKey(WxaLiteAppInfo.KEY_LITE_APP)) {
            this.f27549f = (WxaLiteAppInfo) getArguments().getParcelable(WxaLiteAppInfo.KEY_LITE_APP);
            rc.c.c("WxaLiteAp.WxaLiteAppBaseFragment", "getWxaLiteAppInfo from Arguments KEY_LITE_APP", new Object[0]);
        } else {
            if (getArguments().containsKey(WxaLiteAppInfo.KEY_LITE_APP_ID)) {
                O(getArguments().getString(WxaLiteAppInfo.KEY_LITE_APP_ID), "");
                throw null;
            }
            if (getActivity().getIntent().hasExtra(WxaLiteAppInfo.KEY_LITE_APP)) {
                this.f27549f = (WxaLiteAppInfo) getActivity().getIntent().getParcelableExtra(WxaLiteAppInfo.KEY_LITE_APP);
                rc.c.c("WxaLiteAp.WxaLiteAppBaseFragment", "getWxaLiteAppInfo from Activity Intent KEY_LITE_APP", new Object[0]);
            } else {
                if (getActivity().getIntent().hasExtra(WxaLiteAppInfo.KEY_LITE_APP_ID)) {
                    O(getActivity().getIntent().getStringExtra(WxaLiteAppInfo.KEY_LITE_APP_ID), "");
                    throw null;
                }
                rc.c.e("WxaLiteAp.WxaLiteAppBaseFragment", "Not contains app info.", new Object[0]);
            }
        }
        if (getArguments().containsKey("query")) {
            this.f27553m = getArguments().getString("query");
            rc.c.c("WxaLiteAp.WxaLiteAppBaseFragment", "mQuery from Arguments KEY_QUERY", new Object[0]);
        } else if (getActivity().getIntent().hasExtra("query")) {
            this.f27553m = getActivity().getIntent().getStringExtra("query");
            rc.c.c("WxaLiteAp.WxaLiteAppBaseFragment", "mQuery from Activity Intent KEY_QUERY", new Object[0]);
        } else {
            rc.c.e("WxaLiteAp.WxaLiteAppBaseFragment", "Not contains query info.", new Object[0]);
        }
        if (getArguments().containsKey(WxaLiteAppInfo.KEY_PAGE)) {
            this.f27552i = getArguments().getString(WxaLiteAppInfo.KEY_PAGE);
            rc.c.c("WxaLiteAp.WxaLiteAppBaseFragment", "mPage from Arguments KEY_PAGE", new Object[0]);
        } else if (getActivity().getIntent().hasExtra(WxaLiteAppInfo.KEY_PAGE)) {
            this.f27552i = getActivity().getIntent().getStringExtra(WxaLiteAppInfo.KEY_PAGE);
            rc.c.c("WxaLiteAp.WxaLiteAppBaseFragment", "mPage from Activity Intent KEY_PAGE", new Object[0]);
        } else {
            rc.c.e("WxaLiteAp.WxaLiteAppBaseFragment", "Not contains page info.", new Object[0]);
        }
        if (getActivity().getIntent().hasExtra("bundle")) {
            Bundle bundleExtra = getActivity().getIntent().getBundleExtra("bundle");
            if (bundleExtra.containsKey(WxaLiteAppInfo.KEY_NEW_TAB)) {
                bundleExtra.getBoolean(WxaLiteAppInfo.KEY_NEW_TAB, false);
            }
        }
        WxaLiteAppInfo wxaLiteAppInfo = this.f27549f;
        LiteAppCenter.PageInfo pageInfoQueryPreloadAppInfo = LiteAppCenter.queryPreloadAppInfo(wxaLiteAppInfo.appId, this.f27552i, wxaLiteAppInfo.path);
        long j16 = pageInfoQueryPreloadAppInfo.appUuid;
        rc.c.c("WxaLiteAp.WxaLiteAppFragment", "queryPreloadAppUuid: %d", Long.valueOf(j16));
        if (j16 == 0) {
            this.f27586o = LiteAppCenter.genAppUuid();
        } else {
            this.f27586o = j16;
            this.f27554n = pageInfoQueryPreloadAppInfo.engineId;
        }
        this.f27587p = this.f27586o;
        super.onCreate(bundle);
        rc.c.c("WxaLiteAp.WxaLiteAppFragment", "WxaLiteAppFragment onCreate mContentView: " + this.f27590s, new Object[0]);
        FrameLayout frameLayout = this.f27590s;
        if (frameLayout != null) {
            tc.h hVarC = tc.f.c(frameLayout);
            this.G = hVarC;
            hVarC.a(this.H);
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCreateLitePageViewFinish(LiteAppCenter.PageInfo pageInfo) {
        this.f27588q = pageInfo;
        WxaLiteAppStartReport wxaLiteAppStartReport = this.F;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WxaLiteAppStartReport wxaLiteAppStartReport2 = this.F;
        wxaLiteAppStartReport.E = jCurrentTimeMillis - wxaLiteAppStartReport2.D;
        wxaLiteAppStartReport2.C = pageInfo.success;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        WxaLiteAppStartReport wxaLiteAppStartReport3 = this.F;
        wxaLiteAppStartReport2.F = jCurrentTimeMillis2 - wxaLiteAppStartReport3.f27529i;
        wxaLiteAppStartReport3.f27543z = pageInfo.isPreload;
        if (wxaLiteAppStartReport3.G != 0) {
            P(wxaLiteAppStartReport3);
        }
        Map flutterViewParams = getFlutterViewParams();
        if (flutterViewParams != null) {
            HashMap map = (HashMap) flutterViewParams;
            if (map.containsKey("appId")) {
                this.f27551h = String.valueOf(map.get("appId"));
            }
            if (map.containsKey("appPtr")) {
                Long.valueOf(map.get("appPtr").toString()).longValue();
            }
            if (map.containsKey("pageViewId")) {
                this.f27589r = Long.valueOf(map.get("pageViewId").toString()).longValue();
            }
            if (map.containsKey("activityId")) {
                this.f27547d = map.get("activityId").toString();
            }
            if (map.containsKey("pageRenderPtr")) {
                Long.valueOf(map.get("pageRenderPtr").toString()).longValue();
            }
        }
        S();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z16;
        String str;
        String str2;
        String str3;
        if (getActivity().getIntent().hasExtra("bundle")) {
            Bundle bundleExtra = getActivity().getIntent().getBundleExtra("bundle");
            boolean z17 = bundleExtra.containsKey(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT) ? bundleExtra.getBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, false) : false;
            if (bundleExtra.containsKey("sourceType")) {
                this.f27597z = bundleExtra.getString("sourceType");
            }
            if (bundleExtra.containsKey("enableActions")) {
                this.A = bundleExtra.getStringArray("enableActions");
            }
            if (bundleExtra.containsKey("enableViews")) {
                this.B = bundleExtra.getStringArray("enableViews");
            }
            if (bundleExtra.containsKey("engineId")) {
                this.f27554n = bundleExtra.getInt("engineId");
            }
            z16 = z17;
        } else {
            z16 = false;
        }
        FragmentActivity activity = getActivity();
        this.I = activity.getIntent().getLongExtra(WxaLiteAppInfo.KEY_DATA_UUID, -1L);
        if (this.f27549f == null) {
            rc.c.b("WxaLiteAp.WxaLiteAppFragment", "no WxaLiteAppInfo!", new Object[0]);
            getActivity().finish();
            return null;
        }
        if (activity.getIntent().hasExtra("report")) {
            this.F = (WxaLiteAppStartReport) activity.getIntent().getParcelableExtra("report");
        } else {
            WxaLiteAppStartReport wxaLiteAppStartReport = new WxaLiteAppStartReport();
            this.F = wxaLiteAppStartReport;
            wxaLiteAppStartReport.f27524d = this.f27551h;
            wxaLiteAppStartReport.f27526f = this.f27552i;
            wxaLiteAppStartReport.f27525e = this.f27553m;
            wxaLiteAppStartReport.f27529i = System.currentTimeMillis();
        }
        this.F.D = System.currentTimeMillis();
        LiteAppReporter liteAppReporter = WxaLiteAppUI.f27619y1;
        this.D = liteAppReporter;
        this.F.I = liteAppReporter;
        LiteAppCenter.setReporter(this.f27586o, liteAppReporter);
        LiteAppCenter.setIsHalfScreen(this.f27586o, true);
        WxaLiteAppUI.f27619y1 = null;
        this.f27591t = LiteAppCenter.isCurrentDarkMode();
        this.f27589r = 0L;
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        tc.f fVar = new tc.f(getContext(), viewOnCreateView);
        this.f27590s = fVar;
        fVar.addView(viewOnCreateView, 0, new ViewGroup.LayoutParams(-1, -1));
        tc.h hVarC = tc.f.c(this.f27590s);
        this.G = hVarC;
        hVarC.a(this.H);
        if (bundle != null) {
            String string = bundle.getString("queryParam");
            rc.c.c("WxaLiteAp.WxaLiteAppFragment", "savedInstanceState is not null query:%s bundle:%s", this.f27553m, bundle.toString());
            if (string != null && ((str3 = this.f27553m) == null || str3.isEmpty())) {
                this.f27553m = string;
            }
        }
        LiteAppCenter.LVUICallback lVUICallback = new LiteAppCenter.LVUICallback(this.f27551h, this);
        this.C = lVUICallback;
        LiteAppCenter.OpenExtraData uICallback = LiteAppCenter.setUICallback(this.f27586o, lVUICallback);
        if (uICallback != null && (str2 = uICallback.query) != null) {
            this.f27553m = str2;
        }
        WxaLiteAppInfo wxaLiteAppInfo = this.f27549f;
        if (wxaLiteAppInfo != null) {
            String str4 = wxaLiteAppInfo.appId;
            this.f27551h = str4;
            this.C.appId = str4;
            sc.d.f354658b.a().a(new sc.a(str4));
            rc.c.c("WxaLiteAp.WxaLiteAppFragment", "Use WxaLiteAppInfo", new Object[0]);
            if (this.D != null) {
                HashMap<String, String> map = new HashMap<>();
                map.put(WxaLiteAppInfo.KEY_PAGE, this.f27552i);
                map.put("query", this.f27553m);
                this.D.logStart(StartAction.LOAD_HOME_PAGE, map);
            }
            try {
                LiteAppReferrerInfo liteAppReferrerInfo = this.f27549f.referrerInfo;
                this.f27596y = liteAppReferrerInfo == null ? "" : liteAppReferrerInfo.toJsonString();
            } catch (Exception unused) {
                this.f27596y = "";
            }
            if (this.f27596y.isEmpty()) {
                if (uICallback != null && (str = uICallback.referrerInfo) != null) {
                    this.f27596y = str;
                } else if (bundle != null) {
                    String string2 = bundle.getString("referrerInfo", "");
                    this.f27596y = string2;
                    rc.c.c("WxaLiteAp.WxaLiteAppFragment", "savedInstanceState is not null referrerInfo:%s", string2);
                }
            }
            String str5 = this.f27551h;
            WxaLiteAppInfo wxaLiteAppInfo2 = this.f27549f;
            String strCheckGlobalPkg = LiteAppCenter.checkGlobalPkg(LiteAppCenter.readPageConfig(str5, wxaLiteAppInfo2.path, wxaLiteAppInfo2.signatureKey, this.f27552i));
            WxaLiteAppInfo wxaLiteAppInfo3 = this.f27549f;
            LiteAppCenter.showView(wxaLiteAppInfo3.appId, this.f27552i, this.f27553m, this.f27596y, wxaLiteAppInfo3.path, wxaLiteAppInfo3.signatureKey, this.f27554n, this.f27586o, z16, this.f27597z, this.A, this.B, this.D, this.f27593v ? 1 : 2, strCheckGlobalPkg);
        }
        FrameLayout frameLayout = this.f27590s;
        if (frameLayout != null) {
            if (!frameLayout.isAttachedToWindow()) {
                this.f27590s.addOnAttachStateChangeListener(new u(this));
            } else if (this.f27590s != null) {
                this.f27590s.getViewTreeObserver().addOnGlobalLayoutListener(new v(this, new WeakReference(this)));
            }
        }
        return this.f27590s;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        tc.g gVar;
        super.onDestroy();
        LiteAppCenter.unsetUICallback(this.f27586o, this.C);
        LiteAppCenter.unsetReporter(this.f27586o);
        sc.d.f354658b.a().c(this.f27551h);
        tc.h hVar = this.G;
        if (hVar == null || (gVar = this.H) == null) {
            return;
        }
        hVar.f363429f.remove(gVar);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        String str = this.f27553m;
        if (str != null && str.length() <= 307200) {
            bundle.putString("queryParam", this.f27553m);
        }
        if (!this.f27596y.isEmpty() && this.f27596y.length() <= 307200) {
            bundle.putString("referrerInfo", this.f27596y);
        }
        Object[] objArr = new Object[3];
        String str2 = this.f27553m;
        objArr[0] = str2;
        objArr[1] = Integer.valueOf(str2 != null ? str2.length() : 0);
        objArr[2] = bundle.toString();
        rc.c.c("WxaLiteAp.WxaLiteAppFragment", "onSaveInstanceState query:%s len:%d bundle:%s", objArr);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onShowPageTimeStamp(long j16, LiteAppCenter.PageShowInfo pageShowInfo) {
        WxaLiteAppStartReport wxaLiteAppStartReport = this.F;
        if (wxaLiteAppStartReport != null) {
            wxaLiteAppStartReport.H = pageShowInfo;
            wxaLiteAppStartReport.G = pageShowInfo.timestamp - wxaLiteAppStartReport.f27529i;
            if (wxaLiteAppStartReport.F != 0) {
                P(wxaLiteAppStartReport);
            }
        }
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        LiteAppCenter.setLocale(Locale.getDefault().getLanguage(), Locale.getDefault().getCountry());
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void rightGestureEvent(String str, boolean z16) throws JSONException {
        String str2 = z16 ? "gesture" : "backpress";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_REASON, str2);
        } catch (JSONException unused) {
        }
        LiteAppCenter.publishGlobalEvent(this.f27586o, Integer.parseInt(str), "app.rightGesture", jSONObject);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setCanOverScroll(boolean z16) {
        this.f27595x = z16;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setFlags(int i16) {
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setForbidRightGestureEnable(boolean z16) {
        HashMap map = new HashMap();
        map.put("activityId", String.valueOf(this.f27587p));
        map.put("enable", Boolean.valueOf(z16));
        new Handler(Looper.getMainLooper()).post(new w(this, map));
        this.f27594w = z16;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setKeepScreenOn(boolean z16) {
        new Handler(Looper.getMainLooper()).post(new y(this, z16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setPageOrientation(int i16) {
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setScreenshotEnabled(boolean z16) {
        new Handler(Looper.getMainLooper()).post(new z(this, z16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void showPage(LiteAppCenter.PageInfo pageInfo) {
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void vibrateLong(long j16) {
        Vibrator vibrator = (Vibrator) getActivity().getSystemService("vibrator");
        if (vibrator == null) {
            return;
        }
        vibrator.vibrate(j16);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void vibrateShort(long j16, int i16) {
        Vibrator vibrator = (Vibrator) getActivity().getSystemService("vibrator");
        if (vibrator == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 26 || !vibrator.hasAmplitudeControl()) {
            vibrator.vibrate(j16);
        } else {
            vibrator.vibrate(VibrationEffect.createOneShot(j16, i16));
        }
    }
}
