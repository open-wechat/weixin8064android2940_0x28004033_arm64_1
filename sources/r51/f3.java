package r51;

import android.hardware.SensorManager;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes11.dex */
public abstract class f3 {

    /* renamed from: d */
    public static SensorManager f342111d;

    /* renamed from: e */
    public static e3 f342112e;

    /* renamed from: a */
    public static final Map f342108a = new HashMap();

    /* renamed from: c */
    public static final Set f342110c = new HashSet();

    /* renamed from: b */
    public static final Set f342109b = new CopyOnWriteArraySet();

    /* renamed from: f */
    public static final Runnable f342113f = new d3();

    public static synchronized boolean a(String str, String str2) {
        Map map = f342108a;
        HashMap map2 = (HashMap) ((HashMap) map).get(str);
        if (map2 == null) {
            return false;
        }
        y2 y2Var = (y2) map2.get(str2);
        if (y2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandMapManager", "[destroyMapView] mapview not exist, err", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMapManager", "destoryMapView map:%s", y2Var);
        map2.remove(str2);
        g(y2Var);
        if (map2.size() <= 0) {
            ((HashMap) map).remove(str);
        }
        ((CopyOnWriteArraySet) f342109b).add(y2Var);
        Runnable runnable = f342113f;
        x3.l(runnable);
        x3.i(runnable, 100L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMapManager", "[destroyMapView]appid:%s, map count:%d", str, Integer.valueOf(map2.size()));
        return true;
    }

    public static synchronized y2 b(String str, String str2) {
        if ("invalid_map_id".equals(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandMapManager", "[getMapView]INVALID_MAP_ID", null);
            return null;
        }
        HashMap map = (HashMap) ((HashMap) f342108a).get(str);
        if (map == null) {
            return null;
        }
        return (y2) map.get(str2);
    }

    public static synchronized void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMapManager", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        if (f342112e == null) {
            f342112e = new e3();
            SensorManager sensorManager = (SensorManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("sensor");
            f342111d = sensorManager;
            f342111d.registerListener(f342112e, sensorManager.getDefaultSensor(3), 1);
        }
    }

    public static synchronized boolean d(String str, String str2, y2 y2Var) {
        if ("invalid_map_id".equals(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandMapManager", "[createMapView]INVALID_MAP_ID", null);
            return false;
        }
        Map map = f342108a;
        HashMap map2 = (HashMap) ((HashMap) map).get(str);
        if (map2 == null) {
            map2 = new HashMap();
            ((HashMap) map).put(str, map2);
        }
        if (map2.containsKey(str2)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandMapManager", "map is exist, return", null);
            return false;
        }
        map2.put(str2, y2Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMapManager", "initMapView appId:%s, mapId:%s", str, str2);
        return true;
    }

    public static synchronized void e(y2 y2Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMapManager", "registerListener map:%s", y2Var);
        Set set = f342110c;
        ((HashSet) set).add(y2Var);
        if (((HashSet) set).size() == 1) {
            c();
        }
    }

    public static synchronized void f() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMapManager", "uninit", null);
        if (f342112e != null && f342111d != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMapManager", "sensorListener uninit", null);
            f342111d.unregisterListener(f342112e);
            f342111d = null;
            f342112e = null;
        }
    }

    public static synchronized void g(y2 y2Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMapManager", "unregisterListener map:%s", y2Var);
        Set set = f342110c;
        ((HashSet) set).remove(y2Var);
        if (((HashSet) set).size() == 0) {
            f();
        }
    }
}
