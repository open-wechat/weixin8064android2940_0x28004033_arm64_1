package kq1;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.datareport.sample.SampleUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y8;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import iw1.c0;
import iw1.d0;
import iw1.e0;
import iw1.l0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import lq1.v;
import nt0.v9;
import org.json.JSONObject;
import ph5.z;
import qr1.e$$j;
import rg0.j1;
import rr1.e$$b;
import vn.w0;

@cv4.b
/* loaded from: classes14.dex */
public class a extends w implements v {

    /* renamed from: r */
    public static Integer f293560r;

    /* renamed from: f */
    public zq1.c f293563f;

    /* renamed from: p */
    public WeakReference f293570p;

    /* renamed from: d */
    public final Boolean f293561d = Boolean.TRUE;

    /* renamed from: e */
    public Boolean f293562e = null;

    /* renamed from: g */
    public final Map f293564g = new HashMap();

    /* renamed from: h */
    public final Map f293565h = new ConcurrentHashMap();

    /* renamed from: i */
    public final List f293566i = new ArrayList();

    /* renamed from: m */
    public final zq1.f f293567m = new zq1.f();

    /* renamed from: n */
    public int f293568n = 0;

    /* renamed from: o */
    public final Map f293569o = new HashMap();

    /* renamed from: q */
    public final tq1.b f293571q = new zq1.d();

    public static int sa() {
        if (f293560r == null) {
            f293560r = Integer.valueOf(((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_data_report_dynamic_params_storage_type, 0));
        }
        return f293560r.intValue();
    }

    public static a ya() {
        return (a) n0.c(a.class);
    }

    public void Ad(String str) {
        m2.j("Amoeba.DataReportService", "[setEnterMethod] enterMethod : " + str, null);
        this.f293567m.f446987k = str;
    }

    public long Ba(Object obj, String str) {
        cr1.a aVarH;
        Object obj2;
        cr1.b bVarJ;
        Object obj3;
        cr1.c cVarL;
        Object obj4;
        if (obj == null || ym5.l.e(str)) {
            return 0L;
        }
        if (zr1.a.n(obj)) {
            int i16 = br1.a.f17489a;
            if (ym5.l.e(str) || (cVarL = br1.a.l(obj, false)) == null || (obj4 = ((ConcurrentHashMap) cVarL.f205535k).get(str)) == null || !(obj4 instanceof Long)) {
                return 0L;
            }
            return ((Long) obj4).longValue();
        }
        if (zr1.a.m(obj)) {
            int i17 = br1.a.f17489a;
            if (ym5.l.e(str) || (bVarJ = br1.a.j(obj, false)) == null || (obj3 = ((ConcurrentHashMap) bVarJ.f205517n).get(str)) == null || !(obj3 instanceof Long)) {
                return 0L;
            }
            return ((Long) obj3).longValue();
        }
        if (zr1.a.i(obj)) {
            int i18 = br1.a.f17489a;
            if (ym5.l.e(str) || (aVarH = br1.a.h(obj, false)) == null || (obj2 = ((ConcurrentHashMap) aVarH.f205503f).get(str)) == null || !(obj2 instanceof Long)) {
                return 0L;
            }
            return ((Long) obj2).longValue();
        }
        if (!zr1.a.j()) {
            m2.e("Amoeba.DataReportService", "[getLastReportTime] param target is not a right type, please cheak!!!", null);
            return 0L;
        }
        throw new RuntimeException("[getLastReportTime] param target is " + obj + ", type of target is error, please cheak !!!");
    }

    public int Ca(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (zr1.a.m(obj)) {
            return br1.a.k(obj);
        }
        cr1.b bVarA = br1.b.a(obj, false);
        if (bVarA == null) {
            return 0;
        }
        return bVarA.f205504a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0205  */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lq1.v Cd(java.lang.Object r11, int r12, oq1.b r13) {
        /*
            Method dump skipped, instructions count: 676
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kq1.a.Cd(java.lang.Object, int, oq1.b):lq1.v");
    }

    public v Ce(Object obj, int i16, int i17) {
        return ae(obj, i16, i17);
    }

    public void Db(String str, int i16, int i17, int i18) {
        jr1.b bVar = jr1.a.a().f283130d;
        if (bVar instanceof com.tencent.mm.plugin.datareport.monitor.adapter.page.a) {
            ((com.tencent.mm.plugin.datareport.monitor.adapter.page.a) bVar).R(System.currentTimeMillis(), str, i16, i17, i18, 0);
        }
    }

    public v Ed(Object obj, String str, String str2, Object obj2) {
        Map map;
        Map map2;
        Map map3;
        if (obj == null || ym5.l.e(str) || ym5.l.e(str2) || obj2 == null || !Ta()) {
            return this;
        }
        Object objKa = Ka(obj);
        if (objKa != null) {
            obj = objKa;
        }
        if (zr1.a.n(obj)) {
            cr1.c cVarL = br1.a.l(obj, true);
            if (cVarL == null || (map3 = cVarL.f205528d) == null) {
                return this;
            }
            Map concurrentHashMap = (Map) ((ConcurrentHashMap) map3).get(str);
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap();
                ((ConcurrentHashMap) map3).put(str, concurrentHashMap);
            }
            concurrentHashMap.put(str2, obj2);
        } else if (zr1.a.m(obj)) {
            cr1.b bVarJ = br1.a.j(obj, true);
            if (bVarJ == null || (map2 = bVarJ.f205511h) == null) {
                return this;
            }
            Map concurrentHashMap2 = (Map) ((ConcurrentHashMap) map2).get(str);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap();
                ((ConcurrentHashMap) map2).put(str, concurrentHashMap2);
            }
            concurrentHashMap2.put(str2, obj2);
        } else if (zr1.a.i(obj)) {
            cr1.a aVarH = br1.a.h(obj, true);
            if (aVarH == null || (map = aVarH.f205499b) == null) {
                return this;
            }
            Map concurrentHashMap3 = (Map) ((ConcurrentHashMap) map).get(str);
            if (concurrentHashMap3 == null) {
                concurrentHashMap3 = new ConcurrentHashMap();
                ((ConcurrentHashMap) map).put(str, concurrentHashMap3);
            }
            concurrentHashMap3.put(str2, obj2);
        } else {
            if (zr1.a.j()) {
                throw new RuntimeException("[setEventParam] param target is " + obj + ", type of target is error, please cheak !!!");
            }
            m2.e("Amoeba.DataReportService", "[setEventParam] param target is not a right type, please cheak!!!", null);
        }
        return this;
    }

    public String Fa(Object obj) {
        cr1.b bVarJ;
        if (obj == null) {
            return null;
        }
        if (!zr1.a.m(obj)) {
            cr1.b bVarA = br1.b.a(obj, false);
            if (bVarA == null) {
                return null;
            }
            return bVarA.f205505b;
        }
        Object objKa = Ka(obj);
        if (objKa != null) {
            obj = objKa;
        }
        if (!zr1.a.m(obj) || (bVarJ = br1.a.j(obj, false)) == null) {
            return null;
        }
        return bVarJ.f205505b;
    }

    public v Fd(Object obj, String str, Map map) {
        Map map2;
        Map map3;
        Map map4;
        if (obj == null || ym5.l.e(str) || map == null || map.size() <= 0 || !Ta()) {
            return this;
        }
        Object objKa = Ka(obj);
        if (objKa != null) {
            obj = objKa;
        }
        if (zr1.a.n(obj)) {
            cr1.c cVarL = br1.a.l(obj, true);
            if (cVarL == null || (map4 = cVarL.f205528d) == null) {
                return this;
            }
            Map concurrentHashMap = (Map) ((ConcurrentHashMap) map4).get(str);
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap();
                ((ConcurrentHashMap) map4).put(str, concurrentHashMap);
            }
            concurrentHashMap.putAll(map);
        } else if (zr1.a.m(obj)) {
            cr1.b bVarJ = br1.a.j(obj, true);
            if (bVarJ == null || (map3 = bVarJ.f205511h) == null) {
                return this;
            }
            Map concurrentHashMap2 = (Map) ((ConcurrentHashMap) map3).get(str);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap();
                ((ConcurrentHashMap) map3).put(str, concurrentHashMap2);
            }
            concurrentHashMap2.putAll(map);
        } else if (zr1.a.i(obj)) {
            cr1.a aVarH = br1.a.h(obj, true);
            if (aVarH == null || (map2 = aVarH.f205499b) == null) {
                return this;
            }
            Map concurrentHashMap3 = (Map) ((ConcurrentHashMap) map2).get(str);
            if (concurrentHashMap3 == null) {
                concurrentHashMap3 = new ConcurrentHashMap();
                ((ConcurrentHashMap) map2).put(str, concurrentHashMap3);
            }
            concurrentHashMap3.putAll(map);
        } else {
            if (zr1.a.j()) {
                throw new RuntimeException("[setEventParams] param target is " + obj + ", type of target is error, please cheak !!!");
            }
            m2.e("Amoeba.DataReportService", "[setEventParams] param target is not a right type, please cheak!!!", null);
        }
        return this;
    }

    public v Fe(View view, String str) {
        if (view != null && !ym5.l.e(str) && Ta()) {
            if (!zr1.a.n(view)) {
                m2.e("Amoeba.DataReportService", "[setViewUniqueId] target is not a view!!!", null);
                return this;
            }
            cr1.c cVarL = br1.a.l(view, true);
            if (cVarL != null) {
                cVarL.f205526b = str;
            }
        }
        return this;
    }

    public void Hb(String str, int i16, int i17, int i18) {
        jr1.b bVar = jr1.a.a().f283130d;
        if (bVar instanceof com.tencent.mm.plugin.datareport.monitor.adapter.page.a) {
            ((com.tencent.mm.plugin.datareport.monitor.adapter.page.a) bVar).b0(System.currentTimeMillis(), str, i16, i17, i18, 0);
        }
    }

    public void He(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        intent.setClass(context, SampleUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/datareport/DataReportService", "showReportSDKSampleUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/datareport/DataReportService", "showReportSDKSampleUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public Map Ia(Object obj) {
        Map map;
        if (obj == null) {
            return null;
        }
        if (zr1.a.n(obj)) {
            cr1.c cVarL = br1.a.l(obj, false);
            if (cVarL == null || (map = cVarL.f205527c) == null) {
                return null;
            }
            return map;
        }
        if (zr1.a.m(obj)) {
            cr1.b bVarJ = br1.a.j(obj, false);
            if (bVarJ == null) {
                return null;
            }
            return bVarJ.f205508e;
        }
        if (zr1.a.i(obj)) {
            cr1.a aVarH = br1.a.h(obj, false);
            if (aVarH == null) {
                return null;
            }
            return aVarH.f205498a;
        }
        cr1.c cVarB = br1.b.b(obj, false);
        if (cVarB != null) {
            return cVarB.f205527c;
        }
        cr1.b bVarA = br1.b.a(obj, false);
        if (bVarA != null) {
            return bVarA.f205508e;
        }
        return null;
    }

    public v Jb(Object obj, String str) {
        cr1.a aVarH;
        if (obj != null && !ym5.l.e(str) && Ta()) {
            if (!zr1.a.m(obj) && !zr1.a.n(obj) && !zr1.a.i(obj)) {
                Map map = br1.b.f17496a;
                if (!ym5.l.e(str)) {
                    cr1.c cVarB = br1.b.b(obj, false);
                    if (cVarB != null) {
                        ((ConcurrentHashMap) cVarB.f205527c).remove(str);
                    }
                    cr1.b bVarA = br1.b.a(obj, false);
                    if (bVarA != null) {
                        ((ConcurrentHashMap) bVarA.f205508e).remove(str);
                    }
                }
            }
            Object objKa = Ka(obj);
            if (objKa != null) {
                obj = objKa;
            }
            if (zr1.a.n(obj)) {
                cr1.c cVarL = br1.a.l(obj, false);
                if (cVarL != null && !ym5.l.e(str)) {
                    ((ConcurrentHashMap) cVarL.f205527c).remove(str);
                }
            } else if (zr1.a.m(obj)) {
                cr1.b bVarJ = br1.a.j(obj, false);
                if (bVarJ != null && !ym5.l.e(str)) {
                    ((ConcurrentHashMap) bVarJ.f205508e).remove(str);
                }
            } else if (zr1.a.i(obj)) {
                int i16 = br1.a.f17489a;
                if (!ym5.l.e(str) && (aVarH = br1.a.h(obj, false)) != null) {
                    ((ConcurrentHashMap) aVarH.f205498a).remove(str);
                }
            }
        }
        return this;
    }

    public void Jc(long j16, String str, Map map) {
        if (Ta()) {
            sq1.b bVarA = sq1.c.a();
            bVarA.f357928a = j16;
            bVarA.f357930c = str;
            bVarA.b(map);
            bVarA.c((List) ((ConcurrentHashMap) this.f293565h).get(str));
            Mc(bVarA.a());
        }
    }

    public void Jd(Object obj, String str, long j16) {
        cr1.a aVarH;
        cr1.b bVarJ;
        if (obj == null || j16 < 0) {
            return;
        }
        if (zr1.a.n(obj)) {
            br1.a.t(obj, str, j16);
            return;
        }
        if (zr1.a.m(obj)) {
            int i16 = br1.a.f17489a;
            if (ym5.l.e(str) || j16 < 0 || (bVarJ = br1.a.j(obj, true)) == null) {
                return;
            }
            ((ConcurrentHashMap) bVarJ.f205517n).put(str, Long.valueOf(j16));
            return;
        }
        if (zr1.a.i(obj)) {
            int i17 = br1.a.f17489a;
            if (ym5.l.e(str) || j16 < 0 || (aVarH = br1.a.h(obj, true)) == null) {
                return;
            }
            ((ConcurrentHashMap) aVarH.f205503f).put(str, Long.valueOf(j16));
            return;
        }
        if (!zr1.a.j()) {
            m2.e("Amoeba.DataReportService", "[setLastReportTime] param target is not a right type, please cheak!!!", null);
            return;
        }
        throw new RuntimeException("[setLastReportTime] param target is " + obj + ", type of target is error, please cheak !!!");
    }

    public Object Ka(Object obj) {
        WeakReference weakReference;
        if (obj == null || (weakReference = (WeakReference) ((WeakHashMap) br1.b.f17498c).get(obj)) == null || weakReference.get() == null) {
            return null;
        }
        return weakReference.get();
    }

    public v Kd(Object obj, int i16) {
        cr1.b bVarJ;
        cr1.b bVarA;
        if (obj != null && i16 >= 0 && Ta()) {
            if (!zr1.a.m(obj)) {
                Map map = br1.b.f17496a;
                if (i16 > 0 && (bVarA = br1.b.a(obj, true)) != null) {
                    bVarA.f205504a = i16;
                }
            }
            Object objKa = Ka(obj);
            if (objKa != null) {
                obj = objKa;
            }
            if (zr1.a.m(obj) && (bVarJ = br1.a.j(obj, true)) != null && i16 > 0) {
                bVarJ.f205504a = i16;
            }
        }
        return this;
    }

    public v Ld(Object obj, qq1.c cVar) {
        if (obj != null && cVar != null && Ta()) {
            Kd(obj, cVar.f339014d);
        }
        return this;
    }

    public long Ma(Object obj, String str) {
        cr1.a aVarH;
        Object obj2;
        cr1.b bVarJ;
        Object obj3;
        cr1.c cVarL;
        Object obj4;
        if (obj == null || ym5.l.e(str)) {
            return 0L;
        }
        Object objKa = Ka(obj);
        if (objKa != null) {
            obj = objKa;
        }
        if (zr1.a.n(obj)) {
            int i16 = br1.a.f17489a;
            if (ym5.l.e(str) || (cVarL = br1.a.l(obj, false)) == null || (obj4 = ((ConcurrentHashMap) cVarL.f205534j).get(str)) == null || !(obj4 instanceof Long)) {
                return 0L;
            }
            return ((Long) obj4).longValue();
        }
        if (zr1.a.m(obj)) {
            int i17 = br1.a.f17489a;
            if (ym5.l.e(str) || (bVarJ = br1.a.j(obj, false)) == null || (obj3 = ((ConcurrentHashMap) bVarJ.f205516m).get(str)) == null || !(obj3 instanceof Long)) {
                return 0L;
            }
            return ((Long) obj3).longValue();
        }
        if (zr1.a.i(obj)) {
            int i18 = br1.a.f17489a;
            if (ym5.l.e(str) || (aVarH = br1.a.h(obj, false)) == null || (obj2 = ((ConcurrentHashMap) aVarH.f205502e).get(str)) == null || !(obj2 instanceof Long)) {
                return 0L;
            }
            return ((Long) obj2).longValue();
        }
        if (!zr1.a.j()) {
            m2.e("Amoeba.DataReportService", "[getReportInterval] param target is not a right type, please cheak!!!", null);
            return 0L;
        }
        throw new RuntimeException("[getReportInterval] param target is " + obj + ", type of target is error, please cheak !!!");
    }

    public v Mb(Object obj) {
        cr1.a aVarH;
        if (obj != null && Ta()) {
            if (!zr1.a.m(obj) && !zr1.a.n(obj) && !zr1.a.i(obj)) {
                cr1.c cVarB = br1.b.b(obj, false);
                if (cVarB != null) {
                    ((ConcurrentHashMap) cVarB.f205527c).clear();
                }
                cr1.b bVarA = br1.b.a(obj, false);
                if (bVarA != null) {
                    ((ConcurrentHashMap) bVarA.f205508e).clear();
                }
            }
            Object objKa = Ka(obj);
            if (objKa != null) {
                obj = objKa;
            }
            if (zr1.a.n(obj)) {
                cr1.c cVarL = br1.a.l(obj, false);
                if (cVarL != null) {
                    ((ConcurrentHashMap) cVarL.f205527c).clear();
                }
            } else if (zr1.a.m(obj)) {
                cr1.b bVarJ = br1.a.j(obj, false);
                if (bVarJ != null) {
                    ((ConcurrentHashMap) bVarJ.f205508e).clear();
                }
            } else if (zr1.a.i(obj) && (aVarH = br1.a.h(obj, false)) != null) {
                ((ConcurrentHashMap) aVarH.f205498a).clear();
            }
        }
        return this;
    }

    public void Mc(sq1.c cVar) {
        if (cVar == null || !Ta()) {
            return;
        }
        m2.j("Amoeba.DataReportService", "[reportStandardEvent] eventData : " + cVar, null);
        ir1.a aVar = new ir1.a();
        String str = cVar.f357936c;
        aVar.f272170a = str;
        boolean zC = ym5.l.c(str, "cgi_req");
        Map map = cVar.f357937d;
        if (zC || ym5.l.c(str, "cgi_resp")) {
            fr1.b bVar = this.f293563f.f446968c;
            if (bVar != null) {
                aVar.a(((fr1.a) bVar).a(null, yq1.d.a(str, yq1.d.c(this.f293567m.f446978b)), map, str));
            }
        } else {
            aVar.a(map);
        }
        Sa(cVar.f357934a, aVar, cVar.f357938e);
    }

    public v Md(Object obj, boolean z16) {
        if (obj != null && Ta()) {
            if (!zr1.a.m(obj)) {
                m2.e("Amoeba.DataReportService", "[setPageIsFilterFlag] target is not a page!!!", null);
                return this;
            }
            Boolean boolValueOf = Boolean.valueOf(z16);
            cr1.b bVarJ = br1.a.j(obj, true);
            if (bVarJ != null && !ym5.l.e("page_is_filter")) {
                ((ConcurrentHashMap) bVarJ.f205514k).put("page_is_filter", boolValueOf);
            }
        }
        return this;
    }

    public int Na(Object obj) {
        int iIntValue = 0;
        if (obj == null) {
            return 0;
        }
        if (zr1.a.n(obj)) {
            return br1.a.n(obj);
        }
        if (zr1.a.m(obj)) {
            cr1.b bVarJ = br1.a.j(obj, false);
            if (bVarJ != null) {
                Iterator it = ((ConcurrentHashMap) bVarJ.f205515l).keySet().iterator();
                while (it.hasNext()) {
                    iIntValue |= ((Integer) it.next()).intValue();
                }
            }
            return iIntValue;
        }
        if (zr1.a.i(obj)) {
            cr1.a aVarH = br1.a.h(obj, false);
            if (aVarH != null) {
                Iterator it5 = ((ConcurrentHashMap) aVarH.f205501d).keySet().iterator();
                while (it5.hasNext()) {
                    iIntValue |= ((Integer) it5.next()).intValue();
                }
            }
            return iIntValue;
        }
        cr1.c cVarB = br1.b.b(obj, false);
        if (cVarB != null) {
            Iterator it6 = ((ConcurrentHashMap) cVarB.f205533i).keySet().iterator();
            while (it6.hasNext()) {
                iIntValue |= ((Integer) it6.next()).intValue();
            }
        } else {
            cr1.b bVarA = br1.b.a(obj, false);
            if (bVarA != null) {
                Iterator it7 = ((ConcurrentHashMap) bVarA.f205515l).keySet().iterator();
                while (it7.hasNext()) {
                    iIntValue |= ((Integer) it7.next()).intValue();
                }
            }
        }
        return iIntValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Nc(long r8, java.lang.String r10, java.lang.Object r11, java.util.Map r12) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kq1.a.Nc(long, java.lang.String, java.lang.Object, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0150 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List Pa(java.lang.Object r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kq1.a.Pa(java.lang.Object, java.lang.String):java.util.List");
    }

    public void Qb(String str, Object obj, Map map, int i16, boolean z16) {
        Rb(str, obj, map, i16, z16, true);
    }

    public v Qd(Object obj, boolean z16) {
        if (obj != null && Ta()) {
            if (!zr1.a.m(obj)) {
                m2.e("Amoeba.DataReportService", "[setPageIsFullSubPage] target is not a page!!!", null);
                return this;
            }
            Boolean boolValueOf = Boolean.valueOf(z16);
            cr1.b bVarJ = br1.a.j(obj, true);
            if (bVarJ != null && !ym5.l.e("page_is_full_subpage")) {
                ((ConcurrentHashMap) bVarJ.f205514k).put("page_is_full_subpage", boolValueOf);
            }
        }
        return this;
    }

    public String Ra(Object obj) {
        if (obj == null) {
            return null;
        }
        if (zr1.a.n(obj)) {
            return br1.a.m(obj);
        }
        cr1.c cVarB = br1.b.b(obj, false);
        if (cVarB == null) {
            return null;
        }
        return cVarB.f205525a;
    }

    public void Rb(String str, Object obj, Map map, int i16, boolean z16, boolean z17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i16));
        ic(str, obj, map, 1, arrayList, true, z17, z16);
    }

    public v Rd(Object obj, String str) {
        cr1.b bVarJ;
        cr1.b bVarA;
        if (obj != null && !ym5.l.e(str) && Ta()) {
            if (!zr1.a.m(obj)) {
                Map map = br1.b.f17496a;
                if (!ym5.l.e(str) && (bVarA = br1.b.a(obj, true)) != null) {
                    bVarA.f205505b = str;
                }
            }
            Object objKa = Ka(obj);
            if (objKa != null) {
                obj = objKa;
            }
            if (zr1.a.m(obj) && (bVarJ = br1.a.j(obj, true)) != null && !ym5.l.e(str)) {
                bVarJ.f205505b = str;
            }
        }
        return this;
    }

    public final void Sa(long j16, ir1.a aVar, List list) {
        if (aVar == null || list == null || list.size() <= 0) {
            return;
        }
        HashMap map = null;
        m2.j("Amoeba.DataReportService", "[handleReportData] reportData : " + aVar + ", routeRules : " + list, null);
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        synchronized (this.f293564g) {
            for (String str : ((HashMap) this.f293564g).keySet()) {
                map3.put(str, ((HashMap) this.f293564g).get(str));
            }
        }
        if (map3.size() > 0) {
            map2.putAll(map3);
        }
        HashMap map4 = new HashMap();
        aa(aVar.f272170a, map4);
        this.f293567m.f446986j = aVar.f272170a;
        Map map5 = aVar.f272171b;
        if (map5 != null && ((HashMap) map5).size() > 0) {
            map4.putAll(map5);
        }
        tq1.b bVar = this.f293563f.f446967b;
        if (bVar != null) {
            ((zq1.d) bVar).a(map2);
        }
        String str2 = aVar.f272170a;
        if (!ym5.l.e(str2)) {
            map2.put("report_seq", Integer.valueOf(this.f293568n));
            this.f293568n++;
            HashMap map6 = (HashMap) this.f293569o;
            int iIntValue = map6.containsKey(str2) ? ((Integer) map6.get(str2)).intValue() : 0;
            map2.put("event_seq", Integer.valueOf(iIntValue));
            map6.put(str2, Integer.valueOf(iIntValue + 1));
        }
        if (this.f293563f.f446968c != null) {
            if (!ym5.l.e(aVar.f272170a)) {
                map = new HashMap();
                if (map2.size() > 0) {
                    map.putAll(map2);
                }
                if (map4.size() > 0) {
                    map.put("udf_kv", map4);
                }
            }
            if (map == null || map.size() <= 0) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sq1.d dVar = (sq1.d) it.next();
                synchronized (this.f293566i) {
                    Iterator it5 = ((ArrayList) this.f293566i).iterator();
                    while (it5.hasNext()) {
                        oq1.a aVar2 = (oq1.a) it5.next();
                        if (aVar2.a() == dVar.f357940a && aVar2.b(j16, aVar.f272170a, map, dVar)) {
                            break;
                        }
                    }
                }
                String str3 = aVar.f272170a;
                int i16 = dVar.f357940a;
                int i17 = dVar.f357941b;
                if (a.b.c().f17a) {
                    j6.a.f().a(map, str3, j16, i16, i17);
                }
            }
        }
    }

    public boolean Ta() {
        if (!this.f293561d.booleanValue()) {
            return false;
        }
        if (this.f293562e == null) {
            this.f293562e = Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_data_report_cloud_switch, true));
            m2.j("Amoeba.DataReportService", "[isOpenSwitch] cloudSwitch : " + this.f293562e, null);
        }
        return this.f293562e.booleanValue();
    }

    public void Vc(long j16, String str, Map map, List list) {
        if (Ta()) {
            sq1.b bVarA = sq1.c.a();
            bVarA.f357928a = j16;
            bVarA.f357930c = str;
            bVarA.b(map);
            bVarA.c(list);
            Mc(bVarA.a());
        }
    }

    public v Wc(Object obj) {
        cr1.a aVarH;
        if (obj != null && Ta()) {
            if (!zr1.a.m(obj) && !zr1.a.n(obj) && !zr1.a.i(obj)) {
                cr1.c cVarB = br1.b.b(obj, false);
                if (cVarB != null) {
                    cVarB.a();
                }
                cr1.b bVarA = br1.b.a(obj, false);
                if (bVarA != null) {
                    bVarA.a();
                }
            }
            Object objKa = Ka(obj);
            if (objKa != null) {
                obj = objKa;
            }
            if (zr1.a.n(obj)) {
                cr1.c cVarL = br1.a.l(obj, false);
                if (cVarL != null) {
                    cVarL.a();
                }
                if (obj instanceof View) {
                    View view = (View) obj;
                    qr1.e.fa().Ca(view);
                    rr1.e.fa().ma(view);
                }
            } else if (zr1.a.m(obj)) {
                cr1.b bVarJ = br1.a.j(obj, false);
                if (bVarJ != null) {
                    bVarJ.a();
                }
            } else if (zr1.a.i(obj) && (aVarH = br1.a.h(obj, false)) != null) {
                ((ConcurrentHashMap) aVarH.f205498a).clear();
                ((ConcurrentHashMap) aVarH.f205499b).clear();
                ((CopyOnWriteArrayList) aVarH.f205500c).clear();
                ((ConcurrentHashMap) aVarH.f205501d).clear();
                ((ConcurrentHashMap) aVarH.f205502e).clear();
                ((ConcurrentHashMap) aVarH.f205503f).clear();
            }
        }
        return this;
    }

    public v Wd(Object obj, String str, Object obj2) {
        cr1.a aVarH;
        if (obj != null && !ym5.l.e(str) && obj2 != null && Ta()) {
            if (!zr1.a.m(obj) && !zr1.a.n(obj) && !zr1.a.i(obj)) {
                Map map = br1.b.f17496a;
                if (!ym5.l.e(str) && !ym5.l.e(str)) {
                    cr1.c cVarB = br1.b.b(obj, true);
                    if (cVarB != null) {
                        ((ConcurrentHashMap) cVarB.f205527c).put(str, obj2);
                    }
                    cr1.b bVarA = br1.b.a(obj, true);
                    if (bVarA != null) {
                        ((ConcurrentHashMap) bVarA.f205508e).put(str, obj2);
                    }
                }
            }
            Object objKa = Ka(obj);
            if (objKa != null) {
                obj = objKa;
            }
            if (zr1.a.n(obj)) {
                cr1.c cVarL = br1.a.l(obj, true);
                if (cVarL != null && !ym5.l.e(str)) {
                    ((ConcurrentHashMap) cVarL.f205527c).put(str, obj2);
                }
            } else if (zr1.a.m(obj)) {
                cr1.b bVarJ = br1.a.j(obj, true);
                if (bVarJ != null && !ym5.l.e(str)) {
                    ((ConcurrentHashMap) bVarJ.f205508e).put(str, obj2);
                }
            } else if (zr1.a.i(obj)) {
                int i16 = br1.a.f17489a;
                if (!ym5.l.e(str) && (aVarH = br1.a.h(obj, true)) != null) {
                    ((ConcurrentHashMap) aVarH.f205498a).put(str, obj2);
                }
            }
        }
        return this;
    }

    public v Xd(Object obj, Map map) {
        cr1.a aVarH;
        Object obj2;
        Object obj3;
        Object obj4;
        if (obj != null && map != null && map.size() > 0 && Ta()) {
            if (!zr1.a.m(obj) && !zr1.a.n(obj) && !zr1.a.i(obj)) {
                Map map2 = br1.b.f17496a;
                if (map.size() > 0) {
                    cr1.c cVarB = br1.b.b(obj, true);
                    if (cVarB != null) {
                        for (String str : map.keySet()) {
                            if (!ym5.l.e(str) && (obj4 = map.get(str)) != null) {
                                ((ConcurrentHashMap) cVarB.f205527c).put(str, obj4);
                            }
                        }
                    }
                    cr1.b bVarA = br1.b.a(obj, true);
                    if (bVarA != null) {
                        for (String str2 : map.keySet()) {
                            if (!ym5.l.e(str2) && (obj3 = map.get(str2)) != null) {
                                ((ConcurrentHashMap) bVarA.f205508e).put(str2, obj3);
                            }
                        }
                    }
                }
            }
            Object objKa = Ka(obj);
            if (objKa != null) {
                obj = objKa;
            }
            if (zr1.a.n(obj)) {
                cr1.c cVarL = br1.a.l(obj, true);
                if (cVarL != null && map.size() > 0) {
                    for (String str3 : map.keySet()) {
                        if (!ym5.l.e(str3) && (obj2 = map.get(str3)) != null) {
                            ((ConcurrentHashMap) cVarL.f205527c).put(str3, obj2);
                        }
                    }
                }
            } else if (zr1.a.m(obj)) {
                br1.a.r(obj, map);
            } else if (zr1.a.i(obj)) {
                int i16 = br1.a.f17489a;
                if (map.size() > 0 && (aVarH = br1.a.h(obj, true)) != null) {
                    ((ConcurrentHashMap) aVarH.f205498a).putAll(map);
                }
            }
        }
        return this;
    }

    public void Zb(int i16, String str, Map map, int i17, boolean z16) {
        HashMap map2 = new HashMap(map);
        map2.put("page_id", Integer.valueOf(i16));
        Qb(str, null, map2, i17, z16);
    }

    public v Zd(String str, Object obj) {
        if (ym5.l.e(str) || obj == null || !Ta()) {
            return this;
        }
        synchronized (this.f293564g) {
            ((HashMap) this.f293564g).put(str, obj);
        }
        return this;
    }

    public void aa(String str, Map map) {
        if (ym5.l.e(str) || map == null) {
            return;
        }
        zq1.f fVar = this.f293567m;
        fVar.getClass();
        HashMap map2 = new HashMap();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fVar.f446997u;
        Iterator it = concurrentHashMap.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            or1.a aVar = (or1.a) it.next();
            if (aVar.d(fVar.f446996t)) {
                Map map3 = (Map) concurrentHashMap.get(aVar);
                if (map3 != null && map3.size() > 0) {
                    map2.putAll(map3);
                }
            }
        }
        if (map2.size() > 0) {
            map.putAll(map2);
        }
        fVar.getClass();
        HashMap map4 = new HashMap();
        for (or1.a aVar2 : ((ConcurrentHashMap) fVar.f446992p).keySet()) {
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) fVar.f446995s;
            Iterator it5 = concurrentHashMap2.keySet().iterator();
            while (true) {
                if (it5.hasNext()) {
                    or1.a aVar3 = (or1.a) it5.next();
                    if (aVar3.d(aVar2)) {
                        Map map5 = (Map) concurrentHashMap2.get(aVar3);
                        if (map5 != null && map5.size() > 0) {
                            map4.putAll(map5);
                        }
                    }
                }
            }
        }
        if (map4.size() > 0) {
            map.putAll(map4);
        }
        String strC = fVar.c();
        if (!ym5.l.e(strC)) {
            map.put("session_id", strC);
        }
        String str2 = fVar.f446984h;
        if (!ym5.l.e(str2)) {
            map.put("last_click_view_id", str2);
        }
        String str3 = fVar.f446986j;
        if (!ym5.l.e(str3)) {
            map.put("last_report_event_id", str3);
        }
        String str4 = fVar.f446982f;
        if (!ym5.l.e(str4)) {
            map.put("biz_id", str4);
        }
        StringBuilder sb6 = new StringBuilder();
        Iterator it6 = ((HashMap) fVar.f446989m).keySet().iterator();
        int i16 = 0;
        while (it6.hasNext()) {
            String strB = fVar.b(((Integer) it6.next()).intValue(), 1);
            if (!ym5.l.e(strB)) {
                sb6.append(strB);
                if (i16 != r1.size() - 1) {
                    sb6.append("|");
                }
            }
            i16++;
        }
        String string = sb6.toString();
        if (!ym5.l.e(string)) {
            map.put("context_id", string);
        }
        String str5 = fVar.f446983g;
        if (ym5.l.e(str5)) {
            return;
        }
        map.put("last_biz_id", str5);
    }

    public v ae(Object obj, int i16, int i17) {
        if (obj != null && Ta()) {
            de(obj, i16, 0, i17, false, false);
        }
        return this;
    }

    public boolean cb(JSONObject jSONObject) {
        String strOptString = jSONObject != null ? jSONObject.optString("eventId") : null;
        if (strOptString == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strOptString2 = jSONObject.optString("params");
        kotlin.jvm.internal.o.d(strOptString2);
        if (strOptString2.length() > 0) {
            linkedHashMap.putAll(uq1.r.f374825a.a(new JSONObject(strOptString2)));
        }
        String strOptString3 = jSONObject.optString("viewId");
        kotlin.jvm.internal.o.d(strOptString3);
        if (strOptString3.length() > 0) {
            linkedHashMap.put("view_id", strOptString3);
        }
        int iOptInt = jSONObject.optInt("pageId");
        if (iOptInt > 0) {
            linkedHashMap.put("page_id", Integer.valueOf(iOptInt));
        }
        ((a) ((v) n0.c(v.class))).Qb(strOptString, null, linkedHashMap, jSONObject.optInt("routeRule"), jSONObject.optBoolean("isBatchReport"));
        return true;
    }

    public void d1(Fragment fragment) {
        if (fragment == null || !Ta()) {
            return;
        }
        nr1.d dVar = nr1.d.f313412d;
        if (nr1.d.f313421p) {
            ConcurrentHashMap concurrentHashMap = nr1.d.f313415g;
            nr1.b bVar = (nr1.b) concurrentHashMap.get(Integer.valueOf(fragment.hashCode()));
            if (bVar == null) {
                bVar = new nr1.b(new WeakReference(fragment), true);
                concurrentHashMap.put(Integer.valueOf(fragment.hashCode()), bVar);
            }
            bVar.f313411l = true;
            ArrayList arrayList = new ArrayList();
            for (Fragment parentFragment = fragment.getParentFragment(); parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
                arrayList.add(parentFragment);
            }
            if (!arrayList.isEmpty()) {
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    dVar.v((Fragment) arrayList.get(size));
                }
            }
            dVar.w(fragment, false);
            dVar.v(fragment);
            dVar.j(fragment);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0116  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lq1.v da(java.lang.Object r6, tq1.a r7) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kq1.a.da(java.lang.Object, tq1.a):lq1.v");
    }

    public v dd(Object obj) {
        if (obj != null && Ta()) {
            Object objKa = Ka(obj);
            if (objKa != null) {
                obj = objKa;
            }
            if (!zr1.a.m(obj)) {
                m2.e("Amoeba.DataReportService", "[resetSessionParams] target is not a page!!!", null);
                return this;
            }
            or1.a aVar = new or1.a(obj);
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f293567m.f446995s;
            Iterator it = concurrentHashMap.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                or1.a aVar2 = (or1.a) it.next();
                if (aVar.d(aVar2)) {
                    Map map = (Map) concurrentHashMap.get(aVar2);
                    if (map != null && map.size() > 0) {
                        map.clear();
                    }
                }
            }
        }
        return this;
    }

    public v de(Object obj, int i16, int i17, int i18, boolean z16, boolean z17) {
        cr1.a aVarH;
        boolean z18;
        List listE;
        boolean z19;
        List listB;
        boolean z26;
        List listE2;
        boolean z27;
        if (obj != null && Ta()) {
            if (!zr1.a.m(obj) && !zr1.a.n(obj) && !zr1.a.i(obj)) {
                cr1.c cVarB = br1.b.b(obj, true);
                if (cVarB != null && (listE2 = zr1.g.e(i16)) != null) {
                    ArrayList arrayList = (ArrayList) listE2;
                    if (arrayList.size() > 0) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Integer) it.next()).intValue();
                            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) cVarB.f205533i;
                            List arrayList2 = (List) concurrentHashMap.get(Integer.valueOf(iIntValue));
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                concurrentHashMap.put(Integer.valueOf(iIntValue), arrayList2);
                            }
                            Iterator it5 = arrayList2.iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    z27 = false;
                                    break;
                                }
                                sq1.d dVar = (sq1.d) it5.next();
                                if (dVar.f357940a == i17 && dVar.f357941b == i18 && dVar.f357942c == z16 && dVar.f357943d == z17) {
                                    z27 = true;
                                    break;
                                }
                            }
                            if (!z27) {
                                sq1.d dVar2 = new sq1.d();
                                dVar2.f357940a = i17;
                                dVar2.f357941b = i18;
                                dVar2.f357942c = z16;
                                dVar2.f357943d = z17;
                                arrayList2.add(dVar2);
                            }
                        }
                    }
                }
                cr1.b bVarA = br1.b.a(obj, true);
                if (bVarA != null && (listB = zr1.g.b(i16)) != null) {
                    ArrayList arrayList3 = (ArrayList) listB;
                    if (arrayList3.size() > 0) {
                        Iterator it6 = arrayList3.iterator();
                        while (it6.hasNext()) {
                            int iIntValue2 = ((Integer) it6.next()).intValue();
                            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) bVarA.f205515l;
                            List arrayList4 = (List) concurrentHashMap2.get(Integer.valueOf(iIntValue2));
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                                concurrentHashMap2.put(Integer.valueOf(iIntValue2), arrayList4);
                            }
                            Iterator it7 = arrayList4.iterator();
                            while (true) {
                                if (!it7.hasNext()) {
                                    z26 = false;
                                    break;
                                }
                                sq1.d dVar3 = (sq1.d) it7.next();
                                if (dVar3.f357941b == i18 && dVar3.f357942c == z16) {
                                    z26 = true;
                                    break;
                                }
                            }
                            if (!z26) {
                                sq1.d dVar4 = new sq1.d();
                                dVar4.f357941b = i18;
                                dVar4.f357942c = z16;
                                arrayList4.add(dVar4);
                            }
                        }
                    }
                }
            }
            Object objKa = Ka(obj);
            Object obj2 = objKa != null ? objKa : obj;
            if (zr1.a.n(obj2)) {
                cr1.c cVarL = br1.a.l(obj2, true);
                if (cVarL != null && (listE = zr1.g.e(i16)) != null) {
                    ArrayList arrayList5 = (ArrayList) listE;
                    if (arrayList5.size() > 0) {
                        Iterator it8 = arrayList5.iterator();
                        while (it8.hasNext()) {
                            int iIntValue3 = ((Integer) it8.next()).intValue();
                            ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) cVarL.f205533i;
                            List arrayList6 = (List) concurrentHashMap3.get(Integer.valueOf(iIntValue3));
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                                concurrentHashMap3.put(Integer.valueOf(iIntValue3), arrayList6);
                            }
                            Iterator it9 = arrayList6.iterator();
                            while (true) {
                                if (!it9.hasNext()) {
                                    z19 = false;
                                    break;
                                }
                                sq1.d dVar5 = (sq1.d) it9.next();
                                if (dVar5.f357940a == i17 && dVar5.f357941b == i18 && dVar5.f357942c == z16 && dVar5.f357943d == z17) {
                                    z19 = true;
                                    break;
                                }
                            }
                            if (!z19) {
                                sq1.d dVar6 = new sq1.d();
                                dVar6.f357940a = i17;
                                dVar6.f357941b = i18;
                                dVar6.f357942c = z16;
                                dVar6.f357943d = z17;
                                arrayList6.add(dVar6);
                            }
                        }
                    }
                }
                List listC = zr1.g.c(br1.a.n(obj2));
                if (listC == null || ((ArrayList) listC).size() <= 0) {
                    if (obj2 instanceof View) {
                        qr1.e.fa().Ca((View) obj2);
                    }
                } else if (obj2 instanceof View) {
                    qr1.e eVarFa = qr1.e.fa();
                    eVarFa.getClass();
                    zr1.i.d(new e$$j(eVarFa, new WeakReference((View) obj2)), 251L);
                }
                List listD = zr1.g.d(br1.a.n(obj2));
                if (listD == null || ((ArrayList) listD).size() <= 0) {
                    if (obj2 instanceof View) {
                        rr1.e.fa().ma((View) obj2);
                    }
                } else if (obj2 instanceof View) {
                    rr1.e eVarFa2 = rr1.e.fa();
                    View view = (View) obj2;
                    eVarFa2.getClass();
                    if (rr1.e.ga()) {
                        zr1.i.c(new e$$b(eVarFa2, view));
                    }
                }
            } else if (zr1.a.m(obj2)) {
                br1.a.s(obj2, i16, i17, i18, z16, z17);
            } else if (zr1.a.i(obj2) && (aVarH = br1.a.h(obj2, true)) != null) {
                ArrayList arrayList7 = (ArrayList) zr1.g.a(i16);
                if (arrayList7.size() > 0) {
                    Iterator it10 = arrayList7.iterator();
                    while (it10.hasNext()) {
                        int iIntValue4 = ((Integer) it10.next()).intValue();
                        ConcurrentHashMap concurrentHashMap4 = (ConcurrentHashMap) aVarH.f205501d;
                        List arrayList8 = (List) concurrentHashMap4.get(Integer.valueOf(iIntValue4));
                        if (arrayList8 == null) {
                            arrayList8 = new ArrayList();
                            concurrentHashMap4.put(Integer.valueOf(iIntValue4), arrayList8);
                        }
                        Iterator it11 = arrayList8.iterator();
                        while (true) {
                            if (!it11.hasNext()) {
                                z18 = false;
                                break;
                            }
                            sq1.d dVar7 = (sq1.d) it11.next();
                            if (dVar7.f357940a == i17 && dVar7.f357941b == i18 && dVar7.f357942c == z16 && dVar7.f357943d == z17) {
                                z18 = true;
                                break;
                            }
                        }
                        if (!z18) {
                            sq1.d dVar8 = new sq1.d();
                            dVar8.f357940a = i17;
                            dVar8.f357941b = i18;
                            dVar8.f357942c = z16;
                            dVar8.f357943d = z17;
                            arrayList8.add(dVar8);
                        }
                    }
                }
            }
        }
        return this;
    }

    public boolean fa(String str) {
        if (!a.b.c().f17a || TextUtils.isEmpty(str)) {
            return false;
        }
        j6.a aVarF = j6.a.f();
        aVarF.getClass();
        if (!TextUtils.isEmpty(str)) {
            String str2 = "[bindSessionId] isMainProcess \uff1a " + a.b.c().f20d;
            if (ch5.b.f23893a != null) {
                m2.j("enricwu.SentinelService", str2, null);
            }
            aVarF.f277411a = str;
            aVarF.f277416f.post(new j6.a$$e(aVarF));
        }
        return true;
    }

    public final void ga() {
        int iH = j1.a() ? j1.b().h() : rg0.m.i();
        if (new rj.v(iH).longValue() <= 0) {
            zr1.i.d(new Runnable() { // from class: kq1.a$$d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f293586d.ga();
                }
            }, 5000L);
            return;
        }
        String str = new rj.v(iH).longValue() + "";
        a.b bVarC = a.b.c();
        bVarC.getClass();
        if (TextUtils.isEmpty(str) || bVarC.f21e == null) {
            return;
        }
        r4.H("mmkv_id_amoeba_default").putString("amoeba_distinct_id", str);
    }

    public void gc(String str, String str2, Map map, int i16, boolean z16) {
        HashMap map2 = new HashMap(map);
        map2.put("view_id", str);
        Qb(str2, null, map2, i16, z16);
    }

    public v ge(Object obj, String str, Object obj2) {
        if (obj != null && !ym5.l.e(str) && obj2 != null && Ta()) {
            Object objKa = Ka(obj);
            if (objKa != null) {
                obj = objKa;
            }
            Map map = null;
            if (!zr1.a.m(obj)) {
                m2.e("Amoeba.DataReportService", "[setSessionParam] target is not a page!!!", null);
                return this;
            }
            or1.a aVar = new or1.a(obj);
            zq1.f fVar = this.f293567m;
            fVar.getClass();
            if (!ym5.l.e(str)) {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fVar.f446995s;
                Iterator it = concurrentHashMap.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    or1.a aVar2 = (or1.a) it.next();
                    if (aVar.d(aVar2)) {
                        map = (Map) concurrentHashMap.get(aVar2);
                        break;
                    }
                }
                if (map == null) {
                    map = new HashMap();
                    concurrentHashMap.put(aVar, map);
                }
                map.put(str, obj2);
            }
        }
        return this;
    }

    public boolean hb(JSONObject jSONObject) {
        String strOptString = jSONObject != null ? jSONObject.optString("eventId") : null;
        if (strOptString == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strOptString2 = jSONObject.optString("params");
        kotlin.jvm.internal.o.d(strOptString2);
        if (strOptString2.length() > 0) {
            linkedHashMap.putAll(uq1.r.f374825a.a(new JSONObject(strOptString2)));
        }
        String strOptString3 = jSONObject.optString("viewId");
        kotlin.jvm.internal.o.d(strOptString3);
        if (strOptString3.length() > 0) {
            linkedHashMap.put("view_id", strOptString3);
        }
        int iOptInt = jSONObject.optInt("pageId");
        if (iOptInt > 0) {
            linkedHashMap.put("page_id", Integer.valueOf(iOptInt));
        }
        int iOptInt2 = jSONObject.optInt("routeRule");
        boolean zOptBoolean = jSONObject.optBoolean("isRtReport");
        boolean zOptBoolean2 = jSONObject.optBoolean("isBringPageInfo");
        ((a) ((v) n0.c(v.class))).ic(strOptString, null, linkedHashMap, 0, z.w0(new int[]{iOptInt2}), zOptBoolean, jSONObject.optBoolean("isBatchReport"), zOptBoolean2);
        return true;
    }

    public void hc(String str, Object obj, Map map, int i16) {
        if (Ta()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(i16));
            if (Ta()) {
                ic(str, obj, map, 0, arrayList, false, false, false);
            }
        }
    }

    public void ic(String str, Object obj, Map map, int i16, List list, boolean z16, boolean z17, boolean z18) {
        if (Ta()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                sq1.d dVar = new sq1.d();
                dVar.f357940a = i16;
                dVar.f357941b = num.intValue();
                dVar.f357942c = z16;
                dVar.f357943d = z18;
                arrayList.add(dVar);
            }
            sq1.b bVarA = sq1.c.a();
            bVarA.f357928a = System.currentTimeMillis();
            bVarA.f357929b = obj;
            bVarA.f357930c = str;
            bVarA.b(zr1.f.b(map));
            bVarA.c(arrayList);
            bVarA.f357933f = z17;
            mc(bVarA.a());
        }
    }

    public v jd(Object obj) {
        Wc(obj);
        return this;
    }

    public v je(Object obj, Map map) {
        if (obj != null && map != null && map.size() > 0 && Ta()) {
            Object objKa = Ka(obj);
            if (objKa != null) {
                obj = objKa;
            }
            if (!zr1.a.m(obj)) {
                m2.e("Amoeba.DataReportService", "[setSessionParams] target is not a page!!!", null);
                return this;
            }
            this.f293567m.h(new or1.a(obj), map);
        }
        return this;
    }

    public v ke(Object obj, double d16) {
        cr1.c cVarB;
        if (obj != null && d16 > 0.0d && d16 <= 1.0d && Ta()) {
            if (!zr1.a.n(obj)) {
                Map map = br1.b.f17496a;
                if (d16 > 0.0d && d16 <= 1.0d && (cVarB = br1.b.b(obj, true)) != null) {
                    ((ConcurrentHashMap) cVarB.f205532h).put("view_exp_min_rate", Double.valueOf(d16));
                }
            }
            Object objKa = Ka(obj);
            if (objKa != null) {
                obj = objKa;
            }
            if (zr1.a.n(obj)) {
                er1.b.c(br1.a.l(obj, true), "view_exp_min_rate", Double.valueOf(d16));
            }
        }
        return this;
    }

    public v lb(View view) throws NoSuchMethodException, SecurityException {
        if (view != null && Ta()) {
            if (this.f293570p == null) {
                try {
                    ArrayList arrayList = LauncherUI.f185233z;
                    Method declaredMethod = LauncherUI.class.getDeclaredMethod("getInstance", new Class[0]);
                    declaredMethod.setAccessible(true);
                    FragmentActivity fragmentActivity = (FragmentActivity) declaredMethod.invoke(null, new Object[0]);
                    if (fragmentActivity != null) {
                        this.f293570p = new WeakReference(fragmentActivity.getWindow());
                    }
                } catch (Exception unused) {
                }
            }
            WeakReference weakReference = this.f293570p;
            if (weakReference != null && weakReference.get() != null) {
                se(view, ((Window) this.f293570p.get()).getDecorView());
            }
        }
        return this;
    }

    public void lc(String str, Map map, int i16) {
        if (Ta()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(i16));
            if (Ta() && Ta()) {
                ic(str, null, map, 0, arrayList, false, false, false);
            }
        }
    }

    public void ld(long j16, String str, Map map, int i16, boolean z16) {
        if (ym5.l.e(str) || map == null || i16 <= 0 || !Ta()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i16));
        rd(j16, str, map, arrayList, z16);
    }

    public v le(Object obj, long j16) {
        cr1.c cVarB;
        if (obj != null && j16 > 0 && Ta()) {
            if (!zr1.a.n(obj)) {
                Map map = br1.b.f17496a;
                if (j16 > 0 && (cVarB = br1.b.b(obj, true)) != null) {
                    ((ConcurrentHashMap) cVarB.f205532h).put("view_exp_min_time", Long.valueOf(j16));
                }
            }
            Object objKa = Ka(obj);
            if (objKa != null) {
                obj = objKa;
            }
            if (zr1.a.n(obj)) {
                er1.b.c(br1.a.l(obj, true), "view_exp_min_time", Long.valueOf(j16));
            }
        }
        return this;
    }

    public void ma(final int i16) {
        jr1.b bVar = jr1.a.a().f283130d;
        if (bVar instanceof com.tencent.mm.plugin.datareport.monitor.adapter.page.a) {
            final com.tencent.mm.plugin.datareport.monitor.adapter.page.a aVar = (com.tencent.mm.plugin.datareport.monitor.adapter.page.a) bVar;
            if (i16 == 2) {
                aVar.M(null);
            } else {
                aVar.getClass();
                zr1.i.b(new Runnable() { // from class: com.tencent.mm.plugin.datareport.monitor.adapter.page.a$$d
                    @Override // java.lang.Runnable
                    public final void run() {
                        aVar.f91394x = i16;
                    }
                });
            }
        }
    }

    public void mc(final sq1.c cVar) {
        if (cVar != null) {
            String str = cVar.f357936c;
            if (ym5.l.e(str) || !Ta()) {
                return;
            }
            Object obj = cVar.f357935b;
            Object objKa = Ka(obj);
            if (objKa != null) {
                obj = objKa;
            }
            long j16 = cVar.f357934a;
            final long jCurrentTimeMillis = j16 > 0 ? j16 : System.currentTimeMillis();
            final List listB = yq1.d.b(str, obj);
            final or1.a aVarC = zr1.a.c(obj);
            final boolean zM = zr1.a.m(obj);
            final List listPa = cVar.f357938e;
            if (listPa == null) {
                listPa = Pa(obj, str);
            }
            zr1.i.b(new Runnable() { // from class: kq1.a$$a
                @Override // java.lang.Runnable
                public final void run() {
                    a aVar = this.f293572d;
                    aVar.getClass();
                    StringBuilder sb6 = new StringBuilder("[reportCustomEvent] eventData : ");
                    sq1.c cVar2 = cVar;
                    sb6.append(cVar2);
                    m2.j("Amoeba.DataReportService", sb6.toString(), null);
                    boolean zC = ym5.l.c(cVar2.f357936c, "view_clk");
                    Map map = cVar2.f357937d;
                    long j17 = jCurrentTimeMillis;
                    zq1.f fVar = aVar.f293567m;
                    if (zC && map != null) {
                        Object obj2 = ((ConcurrentHashMap) map).get("view_id");
                        if (obj2 == null || !(obj2 instanceof String)) {
                            fVar.f446984h = "";
                            fVar.f446985i = j17;
                        } else {
                            fVar.f446984h = (String) obj2;
                            fVar.f446985i = j17;
                        }
                    }
                    if (map != null) {
                        ((ConcurrentHashMap) map).put("app_in_time", Long.valueOf(fVar.f446988l));
                    }
                    ir1.a aVar2 = new ir1.a();
                    String str2 = cVar2.f357936c;
                    aVar2.f272170a = str2;
                    fr1.b bVar = aVar.f293563f.f446968c;
                    if (bVar != null) {
                        or1.a aVar3 = aVarC;
                        List list = listB;
                        if (aVar3 == null && cVar2.f357939f) {
                            aVar2.a(((fr1.a) bVar).a(list, yq1.d.a(str2, yq1.d.c(fVar.f446978b)), map, str2));
                        } else if (zM) {
                            aVar2.a(((fr1.a) bVar).a(list, yq1.d.a(str2, aVar3), map, str2));
                        } else {
                            aVar2.a(((fr1.a) bVar).a(list, yq1.d.a(str2, yq1.d.c(aVar3)), map, str2));
                        }
                    }
                    aVar.Sa(j17, aVar2, listPa);
                }
            });
        }
    }

    public boolean ob(int i16, Map map, int i17) {
        boolean z16;
        if (rj.m.b(j1.b().h(), 1000) <= i17) {
            map.put("uin_sample", 1);
            z16 = true;
        } else {
            z16 = false;
        }
        int i18 = com.tencent.mm.sdk.platformtools.z.f182623h;
        if ((i18 == 788529167 || i18 == 788529166) || vs4.c.a()) {
            map.put("uin_inner", 1);
            z16 = true;
        }
        if (y8.a(com.tencent.mm.sdk.platformtools.z.f182623h)) {
            map.put("uin_alpha", 1);
            z16 = true;
        }
        if (qy1.d.g().i(String.format("clicfg_report_sampling_%s", Integer.valueOf(i16)), 0, true, true) != 1) {
            return z16;
        }
        map.put("uin_x", 1);
        return true;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        if (Ta()) {
            tr1.a.b().getClass();
            if (context != null && (context instanceof Application)) {
                ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(tr1.a.b());
            }
            if (ur1.a.f375246c == null) {
                synchronized (ur1.a.class) {
                    if (ur1.a.f375246c == null) {
                        ur1.a.f375246c = new ur1.a();
                    }
                }
            }
            ur1.a aVar = ur1.a.f375246c;
            aVar.getClass();
            he0.a.h().f260744a = aVar;
            ur1.a.f375245b = true;
            jr1.a aVarA = jr1.a.a();
            sr1.c cVar = new sr1.c();
            jr1.b bVar = aVarA.f283130d;
            if (bVar != null) {
                ((com.tencent.mm.plugin.datareport.monitor.adapter.page.a) bVar).f91385o = cVar;
            }
            jr1.b bVar2 = aVarA.f283131e;
            if (bVar2 != null) {
                ((pr1.a) bVar2).f330170i = cVar;
            }
            jr1.b bVar3 = aVarA.f283132f;
            if (bVar3 != null) {
                ((mr1.a) bVar3).f306317d = cVar;
            }
            jr1.a aVarA2 = jr1.a.a();
            jr1.b bVar4 = aVarA2.f283130d;
            if (bVar4 != null) {
                com.tencent.mm.plugin.datareport.monitor.adapter.page.a aVar2 = (com.tencent.mm.plugin.datareport.monitor.adapter.page.a) bVar4;
                m2.j("Amoeba.PageEventMonitor", "[startMonitor]", null);
                tr1.a.b().a(aVar2);
                nr1.d dVar = nr1.d.f313412d;
                p45.b.f324399d.c(dVar);
                nr1.d.f313421p = true;
                if (ur1.a.f375246c == null) {
                    synchronized (ur1.a.class) {
                        if (ur1.a.f375246c == null) {
                            ur1.a.f375246c = new ur1.a();
                        }
                    }
                }
                ur1.a.f375246c.getClass();
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ur1.a.f375244a;
                if (!copyOnWriteArrayList.contains(dVar)) {
                    copyOnWriteArrayList.add(dVar);
                }
                he0.a.h().l(nr1.d.f313418m, nr1.d.f313425t);
                CopyOnWriteArrayList copyOnWriteArrayList2 = nr1.d.f313413e;
                if (!copyOnWriteArrayList2.contains(aVar2)) {
                    copyOnWriteArrayList2.add(aVar2);
                }
                ((ex1.f) ((l0) j1.s(l0.class))).b(aVar2);
                lr1.g gVar = lr1.g.f299316i;
                lr1.g.f299317m = oy1.e.Hb().sa(c0.clicfg_data_report_app_event_monitor_type, 0);
                m2.j("Amoeba.AppEventMonitor", "[startMonitor] mAppEventMonitorType : " + lr1.g.f299317m, null);
                tr1.a.b().a(gVar);
                lr1.g.f299330z.alive();
                zr1.i.d(lr1.f.f299315d, 300L);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                a3.f181960a.registerReceiver(lr1.g.f299329y, intentFilter);
                gVar.k(aVar2);
                aVar2.A.alive();
                aVar2.f91396z.alive();
            }
            jr1.b bVar5 = aVarA2.f283131e;
            if (bVar5 != null) {
                pr1.a aVar3 = (pr1.a) bVar5;
                m2.j("Amoeba.ViewEventMonitor", "[startMonitor]", null);
                l0 l0Var = (l0) j1.s(l0.class);
                if (l0Var != null) {
                    ((ex1.f) l0Var).b(aVar3);
                }
                qr1.e eVarFa = qr1.e.fa();
                eVarFa.getClass();
                he0.a.h().j(qr1.e.C, eVarFa.A);
                he0.a.h().l(qr1.e.D, eVarFa.B);
                ((ArrayList) qr1.e.fa().f339262t).add(aVar3);
                rr1.e eVarFa2 = rr1.e.fa();
                eVarFa2.getClass();
                if (rr1.e.ga()) {
                    he0.a.h().l(rr1.e.f348700n, eVarFa2.f348709m);
                }
                rr1.e eVarFa3 = rr1.e.fa();
                eVarFa3.getClass();
                if (rr1.e.ga()) {
                    ((ArrayList) eVarFa3.f348704e).add(aVar3);
                }
            }
            jr1.b bVar6 = aVarA2.f283132f;
            if (bVar6 != null) {
                mr1.a aVar4 = (mr1.a) bVar6;
                m2.j("Amoeba.MultiEventMonitor", "[startMonitor]", null);
                List list = v9.f314511a;
                synchronized (list) {
                    ((ArrayList) list).add(aVar4);
                }
            }
            zq1.b bVar7 = new zq1.b(null);
            ((ArrayList) bVar7.f446963a).add(new xr1.c());
            ((ArrayList) bVar7.f446963a).add(new xr1.a());
            ((ArrayList) bVar7.f446963a).add(new xr1.b());
            bVar7.f446964b = this.f293571q;
            bVar7.f446965c = new fr1.a();
            zq1.c cVar2 = new zq1.c(bVar7, null);
            this.f293563f = cVar2;
            List list2 = cVar2.f446966a;
            if (list2 != null && ((ArrayList) list2).size() > 0) {
                synchronized (this.f293566i) {
                    ((ArrayList) this.f293566i).addAll(list2);
                }
            }
            Zd("sdk_version", "3.1.1");
            Zd("process_id", Integer.valueOf(Process.myPid()));
            Zd("process_name", ((vg0.c) j1.p().a()).f381488a);
            Zd(TPDownloadProxyEnum.USER_DEVICE_ID, w0.c());
            a.b.c().f17a = zr1.a.j();
            a.b.c().f22f = new uq1.c();
            a.b.c().f21e = new uq1.b();
            ch5.b.f23893a = new uq1.a();
            a.b.c().f23g = new uq1.j();
            boolean zQ = a3.q();
            a.b bVarC = a.b.c();
            if (context == null) {
                bVarC.getClass();
            } else {
                bVarC.f20d = zQ;
                h6.b.a().getClass();
                if (context instanceof Application) {
                    ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(h6.b.a());
                }
                h6.b bVarA = h6.b.a();
                a.a aVar5 = new a.a(bVarC, zQ);
                bVarA.getClass();
                CopyOnWriteArrayList copyOnWriteArrayList3 = h6.b.f259215d;
                if (!copyOnWriteArrayList3.contains(aVar5)) {
                    copyOnWriteArrayList3.add(aVar5);
                }
                if (bVarC.f21e != null && zQ) {
                    r4.H("mmkv_id_amoeba_default").putString("sentinel_main_start", "");
                }
            }
            if (a3.q() && zr1.a.j()) {
                ga();
            }
        }
    }

    public v pe(Object obj, String str) {
        cr1.c cVarL;
        cr1.c cVarB;
        if (obj != null && !ym5.l.e(str) && Ta()) {
            if (!zr1.a.n(obj)) {
                Map map = br1.b.f17496a;
                if (!ym5.l.e(str) && (cVarB = br1.b.b(obj, true)) != null) {
                    cVarB.f205525a = str;
                }
            }
            Object objKa = Ka(obj);
            if (objKa != null) {
                obj = objKa;
            }
            if (zr1.a.n(obj) && (cVarL = br1.a.l(obj, true)) != null) {
                cVarL.f205525a = str;
            }
        }
        return this;
    }

    public void qc(int i16, String str, Map map, int i17) {
        HashMap map2 = new HashMap(map);
        map2.put("page_id", Integer.valueOf(i16));
        lc(str, map2, i17);
    }

    public void rd(long j16, String str, Map map, List list, boolean z16) {
        if (ym5.l.e(str) || map == null || list == null || list.size() <= 0 || !Ta()) {
            return;
        }
        m2.j("Amoeba.DataReportService", "[routeEvent] eventId : " + str + ", params : " + map + ", routeRules : " + list + ", isRtReport : " + z16, null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() > 0) {
                sq1.d dVar = new sq1.d();
                dVar.f357940a = 0;
                dVar.f357941b = num.intValue();
                dVar.f357942c = z16;
                synchronized (this.f293566i) {
                    Iterator it5 = ((ArrayList) this.f293566i).iterator();
                    while (it5.hasNext()) {
                        oq1.a aVar = (oq1.a) it5.next();
                        if (aVar.a() == dVar.f357940a && aVar.b(j16, str, map, dVar)) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public void sb(final String str, final oq1.d dVar) {
        if (dVar == null || !Ta()) {
            return;
        }
        m2.j("Amoeba.DataReportService", "[obtainAllCommonInfo]", null);
        zr1.i.b(new Runnable() { // from class: kq1.a$$g
            @Override // java.lang.Runnable
            public final void run() {
                Map map;
                a aVar = this.f293592d;
                aVar.getClass();
                HashMap map2 = new HashMap();
                String str2 = str;
                aVar.aa(str2, map2);
                yq1.c cVarA = yq1.d.a(str2, yq1.d.c(aVar.f293567m.f446978b));
                if (cVarA != null && (map = cVarA.f438680b) != null && ((HashMap) map).size() > 0) {
                    map2.put("cur_page", map);
                }
                if (map2.size() > 0) {
                    dVar.a(map2);
                }
            }
        });
    }

    public v sd(Object obj, qq1.a aVar) {
        cr1.b bVarJ;
        cr1.b bVarA;
        if (obj != null && aVar != null && Ta()) {
            boolean zM = zr1.a.m(obj);
            int i16 = aVar.f338900d;
            if (!zM) {
                Map map = br1.b.f17496a;
                if (i16 > 0 && (bVarA = br1.b.a(obj, true)) != null) {
                    bVarA.f205507d = i16;
                }
            }
            Object objKa = Ka(obj);
            if (objKa != null) {
                obj = objKa;
            }
            if (zr1.a.m(obj) && (bVarJ = br1.a.j(obj, true)) != null && i16 > 0) {
                bVarJ.f205507d = i16;
            }
        }
        return this;
    }

    public v se(View view, View view2) {
        if (view != null && view2 != null && Ta()) {
            if (!zr1.a.n(view)) {
                m2.e("Amoeba.DataReportService", "[setViewLogicParent] target is not a view!!!", null);
                return this;
            }
            cr1.c cVarL = br1.a.l(view, true);
            if (cVarL != null) {
                cVarL.f205529e = new WeakReference(view2);
            }
        }
        return this;
    }

    public void t4(Fragment fragment) {
        if (fragment == null || !Ta()) {
            return;
        }
        nr1.d.f313412d.t(fragment, false);
    }

    public void vb(final oq1.d dVar) {
        if (dVar == null || !Ta()) {
            return;
        }
        m2.j("Amoeba.DataReportService", "[obtainSessionId]", null);
        zr1.i.b(new Runnable() { // from class: kq1.a$$i
            @Override // java.lang.Runnable
            public final void run() {
                String strC = this.f293598d.f293567m.c();
                if (ym5.l.e(strC)) {
                    return;
                }
                dVar.a(strC);
            }
        });
    }

    public v we(Object obj, Map map) {
        Xd(obj, map);
        return this;
    }

    public v xd(Object obj, int i16, int i17, boolean z16) {
        de(obj, i16, 1, i17, false, z16);
        return this;
    }

    public void yc(String str, String str2, Map map, int i16) {
        HashMap map2 = new HashMap(map);
        map2.put("view_id", str);
        lc(str2, map2, i16);
    }
}
