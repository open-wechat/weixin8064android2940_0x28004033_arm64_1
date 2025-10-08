package x61;

import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.graphics.Rect;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.widget.FrameLayout;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.jsapi.pf;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.utils.u4;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.l2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class f0 extends c0 {
    public static final int CTRL_INDEX = 40;
    public static final String NAME = "getSystemInfo";

    /* renamed from: h, reason: collision with root package name */
    public static BroadcastReceiver f420932h;

    /* renamed from: i, reason: collision with root package name */
    public static final AtomicBoolean f420933i = new AtomicBoolean(false);

    /* renamed from: m, reason: collision with root package name */
    public static final AtomicBoolean f420934m = new AtomicBoolean(false);

    /* renamed from: n, reason: collision with root package name */
    public static final AtomicBoolean f420935n = new AtomicBoolean(false);

    /* renamed from: o, reason: collision with root package name */
    public static final AtomicBoolean f420936o = new AtomicBoolean(false);

    /* renamed from: p, reason: collision with root package name */
    public static final AtomicBoolean f420937p = new AtomicBoolean(false);

    public f0() {
        super(new j());
    }

    public static int E(com.tencent.mm.plugin.appbrand.y yVar) {
        rd1.l lVar;
        int drawnStatusBarHeight;
        p5 p5VarA = pf.a(yVar);
        if (p5VarA != null && (lVar = p5VarA.G) != null && (drawnStatusBarHeight = lVar.getDrawnStatusBarHeight()) != 0) {
            return drawnStatusBarHeight;
        }
        nb1.f statusBar = yVar.e0().getStatusBar();
        m2.e("Luggage.FULL.JsApiGetSystemInfoLU", "getIntersectStatusBarHeight with component(%s %s), use windowStatusBar[%s]", yVar.getAppId(), yVar.getClass().getName(), statusBar);
        if (statusBar != null) {
            return statusBar.f309620a;
        }
        return 0;
    }

    public static void F(Map map, com.tencent.mm.plugin.appbrand.y yVar) {
        n nVar = (n) yVar.B(n.class);
        float fH5 = nVar == null ? 1.0f : nVar.H5();
        map.put("fontSizeSetting", Integer.valueOf(Math.round(16.0f * fH5)));
        map.put("fontSizeScaleFactor", Float.valueOf(fH5));
    }

    public static void G(Map map, com.tencent.mm.plugin.appbrand.y yVar, int i16, int i17) {
        HashMap map2 = new HashMap(6);
        Rect safeAreaInsets = yVar.e0().getSafeAreaInsets();
        if (safeAreaInsets != null) {
            int iE = zc1.z.e(safeAreaInsets.left);
            int iE2 = zc1.z.e(safeAreaInsets.top);
            int iE3 = zc1.z.e(Math.min(safeAreaInsets.right, i16));
            int iE4 = zc1.z.e(Math.min(safeAreaInsets.bottom, i17));
            map2.put("left", Integer.valueOf(iE));
            map2.put("top", Integer.valueOf(iE2));
            map2.put("right", Integer.valueOf(iE3));
            map2.put("bottom", Integer.valueOf(iE4));
            map2.put("width", Integer.valueOf(iE3 - iE));
            map2.put("height", Integer.valueOf(iE4 - iE2));
            map.put("safeArea", map2);
        }
    }

    public void C(com.tencent.mm.plugin.appbrand.y yVar, Map map) {
    }

    @Override // x61.c0
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public Map B(com.tencent.mm.plugin.appbrand.y yVar) {
        int i16;
        Map mapB = super.B(yVar);
        int[] iArrB = u4.b(yVar);
        HashMap map = (HashMap) mapB;
        map.put("windowWidth", Integer.valueOf(zc1.z.e(iArrB[0])));
        map.put("windowHeight", Integer.valueOf(zc1.z.e(iArrB[1])));
        int[] iArrA = u4.a(yVar);
        int i17 = iArrA[0];
        int i18 = iArrA[1];
        map.put("screenWidth", Integer.valueOf(zc1.z.e(i17)));
        map.put("screenHeight", Integer.valueOf(zc1.z.e(i18)));
        map.put("pixelRatio", Float.valueOf(zc1.z.f()));
        map.put("statusBarHeight", Integer.valueOf(zc1.z.e(E(yVar))));
        map.put(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, k2.f(yVar.getContext()));
        map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, com.tencent.mm.sdk.platformtools.a0.a(null, com.tencent.mm.sdk.platformtools.z.f182623h));
        if (yVar.getRuntime() != null && yVar.getRuntime().i0() != null) {
            map.put("benchmarkLevel", Integer.valueOf(((AppBrandSysConfigLU) yVar.getRuntime().i0()).W));
        }
        if (yVar.getRuntime() != null && yVar.getRuntime().P() != null && yVar.getRuntime().P().f()) {
            String appId = yVar.getAppId();
            ue.z zVar = ue.y.f372556b;
            map.put("theme", zVar != null ? zVar.i(appId) : false ? "dark" : "light");
        }
        try {
            int[] iArr = new int[2];
            p5 p5VarA = pf.a(yVar);
            FrameLayout frameLayout = p5VarA == null ? null : p5VarA.I;
            if (frameLayout != null) {
                frameLayout.getLocationOnScreen(iArr);
                i16 = iArr[1];
            } else {
                i16 = 0;
            }
            map.put("screenTop", Integer.valueOf(zc1.z.e(i16)));
        } catch (Exception e16) {
            m2.e("Luggage.FULL.JsApiGetSystemInfoLU", e16.getMessage(), null);
        }
        int i19 = yVar.getContext().getResources().getConfiguration().orientation;
        if (2 == i19) {
            map.put("deviceOrientation", "landscape");
        } else if (1 == i19) {
            map.put("deviceOrientation", "portrait");
        }
        F(mapB, yVar);
        HashMap map2 = new HashMap();
        Context context = yVar.getContext();
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (context != null) {
            AtomicBoolean atomicBoolean = f420933i;
            if (atomicBoolean.get()) {
                map2.put("notificationAuthorized", Boolean.valueOf(f420937p.get()));
            } else {
                map2.put("notificationAuthorized", Boolean.valueOf(new s3.l1(context).a()));
            }
            if (atomicBoolean.get()) {
                map2.put("wifiEnabled", Boolean.valueOf(f420934m.get()));
                map2.put("locationEnabled", Boolean.valueOf(f420935n.get() || f420936o.get()));
            } else {
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                if (wifiManager != null) {
                    map2.put("wifiEnabled", Boolean.valueOf(wifiManager.isWifiEnabled()));
                } else {
                    map2.put("wifiEnabled", Boolean.FALSE);
                }
                map2.put("locationEnabled", Boolean.valueOf(l2.a() || l2.b()));
            }
            try {
                map2.put("locationAuthorized", Boolean.valueOf(ue.u.b(context, null, "android.permission.ACCESS_FINE_LOCATION")));
                map2.put("cameraAuthorized", Boolean.valueOf(ue.u.b(context, null, "android.permission.CAMERA")));
                map2.put("microphoneAuthorized", Boolean.valueOf(ue.u.b(context, null, "android.permission.RECORD_AUDIO")));
            } catch (Exception e17) {
                m2.e("Luggage.FULL.JsApiGetSystemInfoLU", "check permissions exception", e17);
                Boolean bool = Boolean.FALSE;
                map2.put("locationAuthorized", bool);
                map2.put("cameraAuthorized", bool);
                map2.put("microphoneAuthorized", bool);
            }
            boolean z16 = defaultAdapter != null;
            if (z16 && Build.VERSION.SDK_INT >= 31) {
                z16 = ue.u.b(context, null, "android.permission.BLUETOOTH_CONNECT") || ue.u.b(context, null, "android.permission.BLUETOOTH_SCAN") || ue.u.b(context, null, "android.permission.BLUETOOTH_ADVERTISE");
            }
            map2.put("bluetoothAuthorized", Boolean.valueOf(z16));
        } else {
            Boolean bool2 = Boolean.FALSE;
            map2.put("wifiEnabled", bool2);
            map2.put("notificationAuthorized", bool2);
            map2.put("locationEnabled", bool2);
            map2.put("locationAuthorized", bool2);
            map2.put("cameraAuthorized", bool2);
            map2.put("microphoneAuthorized", bool2);
        }
        if (defaultAdapter != null) {
            map2.put("bluetoothEnabled", Boolean.valueOf(defaultAdapter.isEnabled()));
        } else {
            map2.put("bluetoothEnabled", Boolean.FALSE);
        }
        map2.put("phoneCalendarAuthorized", Boolean.TRUE);
        m2.j("Luggage.FULL.JsApiGetSystemInfoLU", "check permissions:%s", map2);
        map.putAll(map2);
        G(mapB, yVar, i17, i18);
        C(yVar, mapB);
        return mapB;
    }

    public f0(j jVar) {
        super(jVar);
    }
}
