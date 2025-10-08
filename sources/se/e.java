package se;

import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.map.geolocation.sapp.TencentLocationListener;
import com.tencent.map.geolocation.sapp.TencentLocationManager;
import com.tencent.map.geolocation.sapp.TencentLocationRequest;
import com.tencent.map.geolocation.sapp.TencentLocationUtils;
import com.tencent.map.geolocation.sapp.internal.TencentExtraKeys;
import com.tencent.mm.app.z;
import com.tencent.mm.plugin.appbrand.jsapi.lbs.h1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import vn.w0;

/* loaded from: classes11.dex */
public abstract class e implements cd1.c {

    /* renamed from: d */
    public volatile TencentLocationManager f354971d;

    /* renamed from: e */
    public TencentLocation f354972e = null;

    /* renamed from: f */
    public long f354973f = 0;

    /* renamed from: g */
    public TencentLocation f354974g = null;

    /* renamed from: h */
    public long f354975h = 0;

    /* renamed from: i */
    public int f354976i = 0;

    /* renamed from: m */
    public String f354977m = "";

    /* renamed from: n */
    public final List f354978n = new CopyOnWriteArrayList();

    /* renamed from: o */
    public final List f354979o = new CopyOnWriteArrayList();

    /* renamed from: p */
    public final List f354980p = new CopyOnWriteArrayList();

    /* renamed from: q */
    public final List f354981q = new CopyOnWriteArrayList();

    /* renamed from: r */
    public final TencentLocationListener f354982r = new c(this);

    /* renamed from: s */
    public final Set f354983s = new HashSet();

    /* renamed from: t */
    public final Runnable f354984t = new d(this);

    public e() {
        m2.j("MicroMsg.DefaultTencentLocationManager", "DefaultTencentLocationManager() construct in process %s", z.f51272c);
    }

    public static void a(e eVar, List list, int i16, String str, cd1.a aVar) {
        eVar.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cd1.b bVar = (cd1.b) it.next();
            if (bVar != null) {
                bVar.j(i16, str, aVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0087 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.lang.String r20, cd1.b r21, android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: se.e.b(java.lang.String, cd1.b, android.os.Bundle):void");
    }

    public cd1.a c(String str, int i16) {
        boolean zEquals = "wgs84".equals(str);
        if (this.f354972e == null || System.currentTimeMillis() - this.f354973f >= i16) {
            return null;
        }
        return e(this.f354972e, zEquals);
    }

    public TencentLocationManager d() {
        if (this.f354971d == null) {
            synchronized (this) {
                if (this.f354971d == null) {
                    if (h1.f76643u != null) {
                        h1.f76643u.booleanValue();
                    } else {
                        h1.f76643u = Boolean.FALSE;
                        h1.f76643u.booleanValue();
                    }
                    if (h1.f76643u.booleanValue()) {
                        z7 z7VarA = z7.a(w6.i(vj0.b.D() + "/lbs" + z.f51272c.substring(a3.f181961b.length() + 1), true));
                        String str = z7VarA.f199965f;
                        if (str != null) {
                            String strK = e8.k(str, false, false);
                            if (!z7VarA.f199965f.equals(strK)) {
                                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                            }
                        }
                        try {
                            TencentExtraKeys.setTencentLog(a3.f181960a, new File(w6.i(z7VarA.toString(), true)));
                        } catch (Exception e16) {
                            m2.o("MicroMsg.DefaultTencentLocationManager", "", e16);
                        }
                    }
                    TencentExtraKeys.setContext(a3.f181960a);
                    try {
                        TencentExtraKeys.setTencentLogCallback(new a(this));
                    } catch (Exception e17) {
                        m2.o("MicroMsg.DefaultTencentLocationManager", "", e17);
                    }
                    if (TextUtils.isEmpty("")) {
                        this.f354971d = TencentLocationManager.getInstance(a3.f181960a);
                    } else {
                        this.f354971d = TencentLocationManager.getInstance(a3.f181960a, new Pair(TencentLocationManager.TYPE_OAID, ""));
                    }
                    this.f354971d.setCoordinateType(0);
                    m2.j("MicroMsg.DefaultTencentLocationManager", "%s Location Sdk Version %s", "", this.f354971d.getVersion());
                }
            }
        }
        return this.f354971d;
    }

    public final cd1.a e(TencentLocation tencentLocation, boolean z16) {
        cd1.a aVar = new cd1.a();
        if (z16) {
            aVar.f22952a = tencentLocation.getLatitude();
            aVar.f22953b = tencentLocation.getLongitude();
            aVar.f22963l = "wgs84";
        } else {
            double[] dArr = new double[2];
            TencentLocationUtils.wgs84ToGcj02(new double[]{tencentLocation.getLatitude(), tencentLocation.getLongitude()}, dArr);
            aVar.f22952a = dArr[0];
            aVar.f22953b = dArr[1];
            aVar.f22963l = "gcj02";
        }
        aVar.f22954c = "gps".equals(tencentLocation.getProvider()) ? "gps" : "network";
        aVar.f22955d = tencentLocation.getSpeed();
        aVar.f22956e = tencentLocation.getAccuracy();
        aVar.f22957f = tencentLocation.getAltitude();
        aVar.f22960i = tencentLocation.getIndoorLocationType();
        aVar.f22961j = tencentLocation.getBearing();
        if (tencentLocation.getExtra() != null) {
            aVar.f22962k = tencentLocation.getExtra().getDouble("steps");
        }
        tencentLocation.getIndoorBuildingId();
        tencentLocation.getIndoorBuildingFloor();
        if (x8.K0(tencentLocation.getIndoorBuildingId())) {
            aVar.f22958g = "";
            aVar.f22959h = "";
        } else {
            aVar.f22958g = tencentLocation.getIndoorBuildingId();
            aVar.f22959h = tencentLocation.getIndoorBuildingFloor();
        }
        return aVar;
    }

    public synchronized boolean f(String str, cd1.b bVar, Bundle bundle) {
        m2.j("MicroMsg.DefaultTencentLocationManager", "[registerLocation]type:%s", str);
        if ("wgs84".equals(str)) {
            Iterator it = ((CopyOnWriteArrayList) this.f354980p).iterator();
            while (it.hasNext()) {
                cd1.b bVar2 = (cd1.b) it.next();
                if (bVar2 != null && bVar2.equals(bVar)) {
                    m2.s("MicroMsg.DefaultTencentLocationManager", "already register", null);
                    return false;
                }
            }
            ((CopyOnWriteArrayList) this.f354980p).add(bVar);
        } else {
            Iterator it5 = ((CopyOnWriteArrayList) this.f354981q).iterator();
            while (it5.hasNext()) {
                cd1.b bVar3 = (cd1.b) it5.next();
                if (bVar3 != null && bVar3.equals(bVar)) {
                    m2.s("MicroMsg.DefaultTencentLocationManager", "already register", null);
                    return false;
                }
            }
            ((CopyOnWriteArrayList) this.f354981q).add(bVar);
        }
        if (bundle != null) {
            String string = bundle.getString("smallAppKey");
            if (!x8.K0(string)) {
                ((HashSet) this.f354983s).add(string);
            }
        }
        boolean z16 = bundle != null && bundle.getBoolean("enableIndoor");
        boolean z17 = ((CopyOnWriteArrayList) this.f354980p).size() + ((CopyOnWriteArrayList) this.f354981q).size() == 1;
        boolean z18 = d().getIndoorStatus() == 2001 || d().getIndoorStatus() == 2002;
        if (z17 || (z16 && !z18)) {
            TencentLocationRequest tencentLocationRequestCreate = TencentLocationRequest.create();
            tencentLocationRequestCreate.setIndoorLocationMode(z16);
            tencentLocationRequestCreate.setInterval(z16 ? 1000L : 2000L);
            StringBuilder sb6 = new StringBuilder();
            Iterator it6 = ((HashSet) this.f354983s).iterator();
            while (it6.hasNext()) {
                sb6.append((String) it6.next());
            }
            tencentLocationRequestCreate.setSmallAppKey(sb6.toString());
            tencentLocationRequestCreate.setAndroidId(w0.c());
            tencentLocationRequestCreate.setOpenId(bundle.getString("openId"));
            m2.j("MicroMsg.DefaultTencentLocationManager", "requestCode %d", Integer.valueOf(d().requestLocationUpdates(tencentLocationRequestCreate, this.f354982r, Looper.getMainLooper())));
        }
        return true;
    }

    public final void g() {
        if (((CopyOnWriteArrayList) this.f354979o).size() > 0 || ((CopyOnWriteArrayList) this.f354978n).size() > 0 || ((CopyOnWriteArrayList) this.f354980p).size() > 0 || ((CopyOnWriteArrayList) this.f354981q).size() > 0) {
            return;
        }
        m2.j("MicroMsg.DefaultTencentLocationManager", "releaseLocationManager", null);
        d().removeUpdates(null);
    }

    public synchronized boolean h(String str, cd1.b bVar, Bundle bundle) {
        m2.j("MicroMsg.DefaultTencentLocationManager", "[unregisterLocation]type:%s", str);
        if ("wgs84".equals(str)) {
            ((CopyOnWriteArrayList) this.f354980p).remove(bVar);
        } else {
            ((CopyOnWriteArrayList) this.f354981q).remove(bVar);
        }
        if (bundle != null) {
            ((HashSet) this.f354983s).remove(bundle.getString("smallAppKey"));
        }
        g();
        return false;
    }
}
