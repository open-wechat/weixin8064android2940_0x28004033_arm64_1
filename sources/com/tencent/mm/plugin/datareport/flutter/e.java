package com.tencent.mm.plugin.datareport.flutter;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import bv4.w;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.OnPageChanegeEvent;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.ym;
import dz0.ea;
import f60.x;
import fc3.k0;
import fc3.n0;
import io.flutter.plugin.common.JSONUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import u01.h;
import ym5.l;
import zq.q;
import zr1.i;

@cv4.b
/* loaded from: classes11.dex */
public class e extends w implements rq1.e, lr1.a, tr1.b, oq1.c {

    /* renamed from: g, reason: collision with root package name */
    public static volatile e f91330g;

    /* renamed from: d, reason: collision with root package name */
    public final Map f91331d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final List f91332e = new CopyOnWriteArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final IListener f91333f;

    private e() {
        final b0 b0Var = b0.f50648d;
        this.f91333f = new IListener<OnPageChanegeEvent>(b0Var) { // from class: com.tencent.mm.plugin.datareport.flutter.FlutterDataReportService$1
            {
                this.__eventId = -160926713;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                HashMap map = new HashMap();
                ym ymVar = ((OnPageChanegeEvent) iEvent).f51925g;
                HashMap map2 = ymVar.f214664f;
                if (map2 != null && map2.size() > 0) {
                    for (Object obj : ymVar.f214664f.keySet()) {
                        Object obj2 = ymVar.f214664f.get(obj);
                        if (obj != null && (obj instanceof String) && obj2 != null) {
                            map.put((String) obj, obj2);
                        }
                    }
                }
                int i16 = ymVar.f214659a;
                String str = ymVar.f214660b;
                int i17 = ymVar.f214661c;
                int i18 = ymVar.f214662d;
                int i19 = ymVar.f214663e;
                boolean z16 = ymVar.f214665g;
                boolean z17 = ymVar.f214666h;
                final e eVar = this.f91326d;
                eVar.getClass();
                if (!l.e(str) && i17 > 0 && z17) {
                    m2.j("Amoeba.FlutterDataReportService", "[pageChange] eventType " + i16 + ", pageName : " + str + ", pageHash : " + i17 + ", pageId : " + i18 + ", bizGroupId : " + i19 + ", isSubPage : " + z16 + ", isFlutterPage : " + z17, null);
                    final HashMap map3 = new HashMap();
                    map3.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
                    map3.put("hash", String.valueOf(i17));
                    final String[] strArr = new String[map3.size()];
                    final String[] strArr2 = new String[map3.size()];
                    int i26 = 0;
                    for (String str2 : map3.keySet()) {
                        strArr[i26] = str2;
                        strArr2[i26] = (String) map3.get(str2);
                        i26++;
                    }
                    if (i16 == 0) {
                        i.a(new Runnable() { // from class: com.tencent.mm.plugin.datareport.flutter.e$$g
                            @Override // java.lang.Runnable
                            public final void run() {
                                Iterator it = ((CopyOnWriteArrayList) eVar.f91332e).iterator();
                                while (it.hasNext()) {
                                    ((ea) ((rq1.f) it.next())).b("native_action_page_in", map3);
                                }
                                u01.f fVarA = u01.g.a();
                                if (fVarA != null) {
                                    ((h) fVarA).g0("native_action_page_in", strArr, strArr2);
                                }
                            }
                        });
                    } else if (i16 == 1) {
                        i.d(new Runnable() { // from class: com.tencent.mm.plugin.datareport.flutter.e$$h
                            @Override // java.lang.Runnable
                            public final void run() {
                                Iterator it = ((CopyOnWriteArrayList) eVar.f91332e).iterator();
                                while (it.hasNext()) {
                                    ((ea) ((rq1.f) it.next())).b("native_action_page_out", map3);
                                }
                                u01.f fVarA = u01.g.a();
                                if (fVarA != null) {
                                    ((h) fVarA).g0("native_action_page_out", strArr, strArr2);
                                }
                            }
                        }, 2000L);
                    }
                }
                return false;
            }
        };
    }

    public static e aa() {
        if (f91330g == null) {
            synchronized (e.class) {
                if (f91330g == null) {
                    f91330g = new e();
                }
            }
        }
        return f91330g;
    }

    @Override // lr1.a
    public void C5(long j16, boolean z16, Activity activity) {
        if (((CopyOnWriteArrayList) this.f91332e).size() == 0) {
            return;
        }
        i.a(new Runnable() { // from class: com.tencent.mm.plugin.datareport.flutter.e$$i
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = ((CopyOnWriteArrayList) this.f91374d.f91332e).iterator();
                while (it.hasNext()) {
                    ((ea) ((rq1.f) it.next())).b("native_action_app_in", new HashMap());
                }
                u01.f fVarA = u01.g.a();
                if (fVarA != null) {
                    ((h) fVarA).g0("native_action_app_in", new String[0], new String[0]);
                }
            }
        });
    }

    @Override // lr1.a
    public void I3(long j16, boolean z16, Activity activity) {
        if (((CopyOnWriteArrayList) this.f91332e).size() == 0) {
            return;
        }
        i.a(new Runnable() { // from class: com.tencent.mm.plugin.datareport.flutter.e$$j
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = ((CopyOnWriteArrayList) this.f91375d.f91332e).iterator();
                while (it.hasNext()) {
                    ((ea) ((rq1.f) it.next())).b("native_action_app_out", new HashMap());
                }
                u01.f fVarA = u01.g.a();
                if (fVarA != null) {
                    ((h) fVarA).g0("native_action_app_out", new String[0], new String[0]);
                }
            }
        });
    }

    @Override // oq1.c
    public void d1(Fragment fragment) {
    }

    public final Map da(Map map) {
        if (map == null || map.isEmpty()) {
            return map;
        }
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj instanceof String) {
                String str2 = (String) obj;
                if (str2.contains("jm|")) {
                    String[] strArrSplit = str2.split("jm\\|");
                    if (strArrSplit.length > 0) {
                        try {
                            map2.put(str, JSONUtil.unwrap(new JSONObject(strArrSplit[strArrSplit.length - 1])));
                        } catch (Exception unused) {
                        }
                    }
                } else if (str2.contains("jl|")) {
                    String[] strArrSplit2 = str2.split("jl\\|");
                    if (strArrSplit2.length > 0) {
                        map2.put(str, JSONUtil.unwrap(new JSONArray(strArrSplit2[strArrSplit2.length - 1])));
                    }
                } else {
                    map2.put(str, obj);
                }
            } else {
                map2.put(str, obj);
            }
        }
        return map2;
    }

    public void fa(long j16, final String str, final Map map, final long j17, final Boolean bool) {
        m2.j("Amoeba.FlutterDataReportService", "[reportCustomCgiEvent] eventId : " + str, null);
        if (j17 == 3) {
            i.b(new Runnable() { // from class: com.tencent.mm.plugin.datareport.flutter.e$$f
                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = str;
                    e eVar = this.f91361d;
                    eVar.getClass();
                    kq1.a aVarYa = kq1.a.ya();
                    int i16 = (int) j17;
                    Map mapDa = eVar.da(map);
                    Iterator it = ((zq.e) ((zq.c) zq.g.f(lq1.w.class)).all()).iterator();
                    while (true) {
                        zq.f fVar = (zq.f) it;
                        if (!fVar.hasNext()) {
                            break;
                        }
                        q qVar = (q) fVar.next();
                        if (qVar.hasKey(Integer.valueOf(i16))) {
                            ((k0) ((lq1.w) qVar.get())).getClass();
                            mapDa = ((n0) ((x) bv4.n0.c(x.class))).sa(str2, mapDa);
                            break;
                        }
                    }
                    aVarYa.Qb(str2, null, mapDa, i16, bool.booleanValue());
                }
            });
        } else {
            kq1.a.ya().Qb(str, null, new HashMap(da(map)), (int) j17, bool.booleanValue());
        }
    }

    @Override // tr1.b
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // tr1.b
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // tr1.b
    public void onActivityPaused(Activity activity) {
        if (((CopyOnWriteArrayList) this.f91332e).size() != 0 && (activity instanceof MMFlutterViewActivity)) {
            m2.j("Amoeba.FlutterDataReportService", "[onActivityPrePaused] activity : " + activity, null);
            final HashMap map = new HashMap();
            map.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, activity.getClass().getSimpleName());
            map.put("hash", String.valueOf(activity.hashCode()));
            final String[] strArr = new String[map.size()];
            final String[] strArr2 = new String[map.size()];
            int i16 = 0;
            for (String str : map.keySet()) {
                strArr[i16] = str;
                strArr2[i16] = (String) map.get(str);
                i16++;
            }
            i.a(new Runnable() { // from class: com.tencent.mm.plugin.datareport.flutter.e$$d
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = ((CopyOnWriteArrayList) this.f91351d.f91332e).iterator();
                    while (it.hasNext()) {
                        ((ea) ((rq1.f) it.next())).b("native_action_page_out", map);
                    }
                    u01.f fVarA = u01.g.a();
                    if (fVarA != null) {
                        ((h) fVarA).g0("native_action_page_out", strArr, strArr2);
                    }
                }
            });
        }
    }

    @Override // tr1.b
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
    }

    @Override // tr1.b
    public void onActivityPostDestroyed(Activity activity) {
    }

    @Override // tr1.b
    public void onActivityPostPaused(Activity activity) {
    }

    @Override // tr1.b
    public void onActivityPostResumed(Activity activity) {
    }

    @Override // tr1.b
    public void onActivityPostSaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // tr1.b
    public void onActivityPostStarted(Activity activity) {
    }

    @Override // tr1.b
    public void onActivityPostStopped(Activity activity) {
    }

    @Override // tr1.b
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
    }

    @Override // tr1.b
    public void onActivityPreDestroyed(Activity activity) {
    }

    @Override // tr1.b
    public void onActivityPrePaused(Activity activity) {
    }

    @Override // tr1.b
    public void onActivityPreResumed(Activity activity) {
    }

    @Override // tr1.b
    public void onActivityPreSaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // tr1.b
    public void onActivityPreStarted(Activity activity) {
    }

    @Override // tr1.b
    public void onActivityPreStopped(Activity activity) {
    }

    @Override // tr1.b
    public void onActivityResumed(Activity activity) {
        if (((CopyOnWriteArrayList) this.f91332e).size() != 0 && (activity instanceof MMFlutterViewActivity)) {
            m2.j("Amoeba.FlutterDataReportService", "[onActivityResumed] activity : " + activity, null);
            final HashMap map = new HashMap();
            map.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, activity.getClass().getSimpleName());
            map.put("hash", String.valueOf(activity.hashCode()));
            final String[] strArr = new String[map.size()];
            final String[] strArr2 = new String[map.size()];
            int i16 = 0;
            for (String str : map.keySet()) {
                strArr[i16] = str;
                strArr2[i16] = (String) map.get(str);
                i16++;
            }
            i.a(new Runnable() { // from class: com.tencent.mm.plugin.datareport.flutter.e$$a
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = ((CopyOnWriteArrayList) this.f91334d.f91332e).iterator();
                    while (it.hasNext()) {
                        ((ea) ((rq1.f) it.next())).b("native_action_page_in", map);
                    }
                    u01.f fVarA = u01.g.a();
                    if (fVarA != null) {
                        ((h) fVarA).g0("native_action_page_in", strArr, strArr2);
                    }
                }
            });
        }
    }

    @Override // tr1.b
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // tr1.b
    public void onActivityStarted(Activity activity) {
    }

    @Override // tr1.b
    public void onActivityStopped(Activity activity) {
    }

    @Override // oq1.c
    public void t4(Fragment fragment) {
    }
}
