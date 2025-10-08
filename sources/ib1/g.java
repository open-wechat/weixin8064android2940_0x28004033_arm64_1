package ib1;

import android.text.TextUtils;
import android.util.SparseIntArray;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.permission.AppRuntimeApiPermissionBundle;
import com.tencent.mm.plugin.appbrand.permission.appidABTest.AppRuntimeAppidABTestPermissionBundle;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class g {

    /* renamed from: n, reason: collision with root package name */
    public static volatile boolean f269093n;

    /* renamed from: o, reason: collision with root package name */
    public static m f269094o;

    /* renamed from: p, reason: collision with root package name */
    public static final SparseIntArray f269095p;

    /* renamed from: q, reason: collision with root package name */
    public static final Map f269096q;

    /* renamed from: r, reason: collision with root package name */
    public static final Map f269097r;

    /* renamed from: s, reason: collision with root package name */
    public static final String[] f269098s;

    /* renamed from: a, reason: collision with root package name */
    public final c1 f269099a;

    /* renamed from: b, reason: collision with root package name */
    public final int f269100b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f269101c;

    /* renamed from: f, reason: collision with root package name */
    public AppRuntimeApiPermissionBundle f269104f;

    /* renamed from: h, reason: collision with root package name */
    public HashMap f269106h;

    /* renamed from: j, reason: collision with root package name */
    public HashMap f269108j;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f269110l;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f269102d = new LinkedList();

    /* renamed from: k, reason: collision with root package name */
    public final List f269109k = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final v55.n0 f269111m = new v55.n0(new g$$a());

    /* renamed from: e, reason: collision with root package name */
    public final Object f269103e = new byte[0];

    /* renamed from: g, reason: collision with root package name */
    public final byte[] f269105g = new byte[0];

    /* renamed from: i, reason: collision with root package name */
    public final Object f269107i = new byte[0];

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f269095p = sparseIntArray;
        sparseIntArray.put(817, 567);
        sparseIntArray.put(819, 539);
        f269096q = new ConcurrentHashMap();
        f269097r = new ConcurrentHashMap();
        f269098s = new String[]{u51.q.NAME, "createDownloadTask", w51.e.NAME, x51.d.NAME, x51.e.NAME, w51.f.NAME, x51.e.NAME};
    }

    public g(c1 c1Var, int i16, boolean z16) {
        this.f269108j = new HashMap();
        this.f269099a = c1Var;
        this.f269100b = i16;
        this.f269101c = z16;
        AppRuntimeApiPermissionBundle appRuntimeApiPermissionBundleE = c1Var.e();
        if (appRuntimeApiPermissionBundleE == null) {
            m2.e("MicroMsg.AppRuntimeApiPermissionController[permission]", "<init> get NULL permission from runtime", null);
        }
        m(appRuntimeApiPermissionBundleE);
        n nVarF = c1Var.f();
        HashMap map = nVarF != null ? nVarF.f269128d : null;
        this.f269106h = map;
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(map == null ? 0 : map.size());
        m2.j("MicroMsg.AppRuntimeApiPermissionController[permission]", "<init> mPluginPermission size:%d", objArr);
        HashMap map2 = this.f269106h;
        if (map2 == null || map2.size() <= 0) {
            this.f269110l = false;
        } else {
            ICommLibReader iCommLibReaderB = c1Var.b();
            Objects.requireNonNull(iCommLibReaderB);
            this.f269110l = Boolean.parseBoolean(iCommLibReaderB.Uc("supportInvokeWithAppId"));
        }
        jb1.b bVarA = c1Var.a();
        if (bVarA != null) {
            HashMap map3 = bVarA.f279030d;
            this.f269108j = map3;
            Object[] objArr2 = new Object[1];
            objArr2[0] = Integer.valueOf(map3 == null ? 0 : map3.size());
            m2.j("MicroMsg.AppRuntimeApiPermissionController[permission]", "mAppidPermission size:%d", objArr2);
        }
    }

    public static String e(Object obj) {
        if (obj instanceof com.tencent.mm.plugin.appbrand.jsapi.h) {
            return ((com.tencent.mm.plugin.appbrand.jsapi.h) obj).k();
        }
        if (obj instanceof Class) {
            Class cls = (Class) obj;
            if (com.tencent.mm.plugin.appbrand.jsapi.h.class.isAssignableFrom(cls)) {
                Map map = f269097r;
                String str = (String) ((ConcurrentHashMap) map).get(cls);
                if (!x8.K0(str)) {
                    return str;
                }
                try {
                    String str2 = (String) new hn5.b(cls, cls).f("NAME");
                    ((ConcurrentHashMap) map).put(cls, str2);
                    return str2;
                } catch (hn5.c e16) {
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    m2.e("MicroMsg.AppRuntimeApiPermissionController[permission]", "getApiNameByClass class:%s, reflect failed %s", cls.getName(), e16);
                    return cls.getSimpleName();
                }
            }
        }
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        m2.e("MicroMsg.AppRuntimeApiPermissionController[permission]", "Unrecognized api type:".concat(obj.getClass().getName()), null);
        return obj.toString();
    }

    public static int h(Object obj) {
        String strE = e(obj);
        if (TextUtils.isEmpty(strE)) {
            m2.e("MicroMsg.AppRuntimeApiPermissionController[permission]", "getCtrlIndex invalid apiNAme, api:%s", obj.toString());
            return 6;
        }
        Map map = f269096q;
        Integer num = (Integer) ((ConcurrentHashMap) map).get(strE);
        if (num != null) {
            return num.intValue();
        }
        int iIntValue = -1;
        try {
            if (obj instanceof Class) {
                Class cls = (Class) obj;
                iIntValue = ((Integer) new hn5.b(cls, cls).f("CTRL_INDEX")).intValue();
            } else {
                iIntValue = ((Integer) hn5.b.h(obj).f("CTRL_INDEX")).intValue();
            }
            ((ConcurrentHashMap) map).put(strE, Integer.valueOf(iIntValue));
        } catch (hn5.c e16) {
            String name = obj instanceof Class ? ((Class) obj).getName() : obj.toString();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            m2.e("MicroMsg.AppRuntimeApiPermissionController[permission]", "getCtrlIndex class:%s, reflect failed %s", name, e16);
        }
        return iIntValue;
    }

    public boolean a(com.tencent.mm.plugin.appbrand.jsapi.l lVar, Class cls) {
        int iD = d(lVar, cls, null, null, h(cls), false);
        if (iD == 1) {
            return true;
        }
        if (iD != 6) {
            return iD != 7 ? iD == 8 : this.f269099a.g();
        }
        ((p0) this.f269111m.b()).Z5(lVar, e(cls));
        return false;
    }

    public j b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, com.tencent.mm.plugin.appbrand.jsapi.h hVar, String str, String str2, int i16, k kVar) throws JSONException {
        boolean zContains;
        if (hVar == null || lVar == null) {
            return j.f269120f;
        }
        r11.b bVarC = this.f269099a.c();
        int iD = d(lVar, hVar, str, str2, h(hVar), true);
        String appId = lVar.getAppId();
        if (kVar != null) {
            kVar.b(iD);
        }
        if (iD == 6) {
            ((p0) this.f269111m.b()).Z5(lVar, hVar.k());
            return j.f269120f;
        }
        if (iD == 1) {
            return ((lVar instanceof t8) && bVarC == r11.b.SUSPEND && xn.a.b(f269098s, hVar.k())) ? new j(-1, String.format(Locale.US, "fail: jsapi has no permission, event=%s, runningState=%s, permissionMsg=%s, detail=%s", hVar.k(), bVarC.name().toLowerCase(), "permission ok", "network api interrupted in suspend state"), f51.f.f225956k) : j.f269121g;
        }
        if (iD != 4) {
            if (iD == 7) {
                return this.f269099a.g() ? j.f269121g : new j(-1, String.format(Locale.US, "fail: jsapi has no permission, event=%s, runningState=%s, permissionMsg=%s, detail=%s", hVar.k(), bVarC.name().toLowerCase(), "permission ok", "jsapi permission required playing audio but current not playing audio in background state"), f51.f.f225956k);
            }
            if (iD != 8) {
                return j.f269120f;
            }
            if (kVar != null) {
                synchronized (this.f269102d) {
                    this.f269102d.addLast(kVar);
                }
            }
            return j.f269119e;
        }
        String strK = hVar.k();
        boolean z16 = false;
        Set setB = kb1.t.f288088d.b(appId, false);
        if (setB != null) {
            synchronized (setB) {
                zContains = setB.contains(strK);
            }
        } else {
            zContains = false;
        }
        if (zContains) {
            return j.f269121g;
        }
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = (com.tencent.mm.plugin.appbrand.jsapi.c0) lVar;
        if (hVar.k().equals(e81.j.NAME)) {
            h21.o0 o0VarI0 = c0Var.getRuntime().i0();
            m2.j("MicroMsg.AppBrandJsApiUserAuth", "getWifiList jump userauth:%b", Boolean.valueOf(!o0VarI0.f258274o));
            z16 = !o0VarI0.f258274o;
        }
        if (z16) {
            return j.f269121g;
        }
        kb1.t.c(new kb1.a0((com.tencent.mm.plugin.appbrand.y) lVar, hVar.k(), str, str2, i16), new i(this, kVar));
        return j.f269119e;
    }

    public int c(byte[] bArr, int i16) {
        int i17 = this.f269100b;
        if (i17 == -1) {
            return 1;
        }
        if (i17 == -2) {
            return 0;
        }
        if (i16 == -2) {
            return 1;
        }
        if (i16 == -1) {
            return this.f269101c ? 1 : 0;
        }
        if (i16 >= bArr.length || i16 < 0) {
            return 0;
        }
        return bArr[i16];
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0198  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int d(com.tencent.mm.plugin.appbrand.jsapi.l r18, java.lang.Object r19, java.lang.String r20, java.lang.String r21, int r22, boolean r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ib1.g.d(com.tencent.mm.plugin.appbrand.jsapi.l, java.lang.Object, java.lang.String, java.lang.String, int, boolean):int");
    }

    public final AppRuntimeAppidABTestPermissionBundle f(String str, int i16, int i17) {
        synchronized (this.f269107i) {
            HashMap map = this.f269108j;
            if (map == null) {
                return null;
            }
            return (AppRuntimeAppidABTestPermissionBundle) map.get(str + (i16 == 1 ? "_weApp" : i16 == 2 ? "_plugin" : "") + i17);
        }
    }

    public final byte[] g(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, r11.b[] bVarArr) {
        AppRuntimeApiPermissionBundle appRuntimeApiPermissionBundle;
        int i16 = this.f269100b;
        if (i16 == -1) {
            return new byte[]{1};
        }
        if (i16 == -2) {
            return new byte[]{0};
        }
        if (TextUtils.isEmpty(str) || ym5.l.c(lVar.getAppId(), str)) {
            synchronized (this.f269103e) {
                appRuntimeApiPermissionBundle = this.f269104f;
            }
        } else {
            synchronized (this.f269105g) {
                appRuntimeApiPermissionBundle = (AppRuntimeApiPermissionBundle) this.f269106h.get(str);
            }
        }
        if (appRuntimeApiPermissionBundle == null) {
            m2.e("MicroMsg.AppRuntimeApiPermissionController[permission]", "getCtrlBytes(appId:%s, invokeAppId:%s) get NULL bundle", lVar.getAppId(), str);
            return new byte[]{0};
        }
        if (!(lVar instanceof t8)) {
            return appRuntimeApiPermissionBundle.f82296d;
        }
        r11.b bVarC = this.f269099a.c();
        int iOrdinal = bVarC.ordinal();
        byte[] bArr = (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) ? appRuntimeApiPermissionBundle.f82297e : appRuntimeApiPermissionBundle.f82296d;
        if (bVarArr == null || bVarArr.length < 1) {
            return bArr;
        }
        bVarArr[0] = bVarC;
        return bArr;
    }

    public final void i() {
        if (this.f269106h == null) {
            return;
        }
        m2.j("MicroMsg.AppRuntimeApiPermissionController[permission]", "notifyNodeOnPluginUpdate", null);
        int i16 = 0;
        while (true) {
            List list = this.f269109k;
            if (i16 >= ((ArrayList) list).size()) {
                return;
            }
            l lVar = (l) ((ArrayList) list).get(i16);
            HashMap map = this.f269106h;
            qa1.d dVar = (qa1.d) lVar;
            dVar.getClass();
            m2.j("MicroMsg.ProxyOnPermissionUpdateListener", "onPluginUpdate", null);
            if (map != null) {
                dVar.f334049a.c(new qa1.c(dVar, map));
            }
            i16++;
        }
    }

    public final void j(AppRuntimeApiPermissionBundle appRuntimeApiPermissionBundle) {
        byte[] bArr = appRuntimeApiPermissionBundle.f82296d;
        int i16 = 0;
        while (true) {
            List list = this.f269109k;
            if (i16 >= list.size()) {
                return;
            }
            qa1.d dVar = (qa1.d) ((l) list.get(i16));
            dVar.getClass();
            m2.j("MicroMsg.ProxyOnPermissionUpdateListener", "onUpdate", null);
            dVar.f334049a.c(new qa1.b(dVar, bArr, appRuntimeApiPermissionBundle.f82297e));
            i16++;
        }
    }

    public final void k() {
        if (this.f269106h == null) {
            m2.e("MicroMsg.AppRuntimeApiPermissionController[permission]", "pluginUpdateNotifyWxCommLib mPluginPermission null", null);
            return;
        }
        m2.j("MicroMsg.AppRuntimeApiPermissionController[permission]", "pluginUpdateNotifyWxCommLib", null);
        HashMap map = new HashMap();
        for (String str : this.f269106h.keySet()) {
            HashMap map2 = new HashMap();
            AppRuntimeApiPermissionBundle appRuntimeApiPermissionBundle = (AppRuntimeApiPermissionBundle) this.f269106h.get(str);
            if (appRuntimeApiPermissionBundle != null) {
                map2.put("fg", appRuntimeApiPermissionBundle.f82296d);
                map2.put("bg", appRuntimeApiPermissionBundle.f82297e);
                map2.put("sp", appRuntimeApiPermissionBundle.f82298f);
                map.put(str, map2);
            }
        }
        ue.f.d(map);
        this.f269099a.d("onPluginPermissionUpdate", new JSONObject(map));
    }

    public void l(HashMap map) {
        synchronized (this.f269107i) {
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(map == null ? 0 : map.size());
            m2.j("MicroMsg.AppRuntimeApiPermissionController[permission]", "updateAppidABTestPermission size:%d", objArr);
            this.f269108j = map;
        }
    }

    public void m(AppRuntimeApiPermissionBundle appRuntimeApiPermissionBundle) {
        if (appRuntimeApiPermissionBundle == null) {
            return;
        }
        synchronized (this.f269103e) {
            AppRuntimeApiPermissionBundle appRuntimeApiPermissionBundle2 = this.f269104f;
            if (appRuntimeApiPermissionBundle2 != null && appRuntimeApiPermissionBundle2.f82296d.length > appRuntimeApiPermissionBundle.f82296d.length) {
                m2.e("MicroMsg.AppRuntimeApiPermissionController[permission]", "updatePermission, old %s, new %s, ignore", appRuntimeApiPermissionBundle2, appRuntimeApiPermissionBundle);
                return;
            }
            this.f269104f = appRuntimeApiPermissionBundle;
            j(appRuntimeApiPermissionBundle);
            m2.j("MicroMsg.AppRuntimeApiPermissionController[permission]", "updatePermission old %s, updated %s", appRuntimeApiPermissionBundle2, appRuntimeApiPermissionBundle);
        }
    }

    public void n(HashMap map) {
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(map == null ? -1 : map.size());
        m2.j("MicroMsg.AppRuntimeApiPermissionController[permission]", "updatePluginPermission size:%d", objArr);
        if (map == null || map.isEmpty()) {
            return;
        }
        synchronized (this.f269105g) {
            if (this.f269106h == null) {
                this.f269106h = new HashMap();
            }
            this.f269106h.putAll(map);
            k();
            i();
        }
    }
}
