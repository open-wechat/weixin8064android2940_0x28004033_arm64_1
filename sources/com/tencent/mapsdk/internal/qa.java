package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import com.tencent.map.tools.net.NetManager;
import com.tencent.map.tools.net.NetStatusListener;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.ac.AnonymousClass2;
import com.tencent.mapsdk.internal.gl;
import com.tencent.mapsdk.internal.gs;
import com.tencent.mapsdk.internal.la;
import com.tencent.mapsdk.internal.qb;
import com.tencent.mapsdk.internal.qc;
import com.tencent.mapsdk.internal.qf;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class qa implements qb.c, qc.a {

    /* renamed from: c, reason: collision with root package name */
    public static final String f32289c = "AUTH_MARKER";

    /* renamed from: a, reason: collision with root package name */
    public final bk f32290a;

    /* renamed from: b, reason: collision with root package name */
    public List<AsyncTask> f32291b;

    /* renamed from: d, reason: collision with root package name */
    public final tr f32292d;

    /* renamed from: e, reason: collision with root package name */
    private final sp f32293e;

    /* renamed from: f, reason: collision with root package name */
    private final rr f32294f;

    /* renamed from: g, reason: collision with root package name */
    private final qh f32295g;

    /* renamed from: h, reason: collision with root package name */
    private final qu f32296h;

    /* renamed from: i, reason: collision with root package name */
    private final ne f32297i;

    /* renamed from: j, reason: collision with root package name */
    private final qf f32298j;

    /* renamed from: k, reason: collision with root package name */
    private final so f32299k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f32300l;

    /* renamed from: m, reason: collision with root package name */
    private WeakReference<TencentMap.OnAuthResultCallback> f32301m;

    /* renamed from: n, reason: collision with root package name */
    private final Map<b, Boolean> f32302n = new ConcurrentHashMap();

    /* renamed from: o, reason: collision with root package name */
    private final b f32303o;

    /* renamed from: p, reason: collision with root package name */
    private final NetStatusListener f32304p;

    public interface a {
        void a(Bitmap bitmap, int i16, int i17);
    }

    public interface b {
        void a(int i16, String str);

        void a(qb.b bVar);
    }

    public qa(bg bgVar) {
        String str;
        String str2;
        b bVar = new b() { // from class: com.tencent.mapsdk.internal.qa.1
            @Override // com.tencent.mapsdk.internal.qa.b
            public final void a(qb.b bVar2) {
            }

            @Override // com.tencent.mapsdk.internal.qa.b
            public final void a(int i16, String str3) {
                ne neVar;
                tr trVar = qa.this.f32292d;
                if (trVar == null || (neVar = trVar.f33689as) == null) {
                    return;
                }
                gs gsVarS = neVar.f30440e.s();
                String str4 = i16 + str3;
                gs.a aVar = gsVarS.f31117a.get(str4);
                if (aVar == null) {
                    aVar = new gs.a();
                    gsVarS.f31117a.put(str4, aVar);
                }
                aVar.f31121b = i16;
                aVar.f31122c = str3;
                aVar.f31120a++;
                gm gmVar = neVar.f30441f;
                gl.a.EnumC0040a enumC0040a = gl.a.EnumC0040a.AUTH;
                gl.b bVar2 = new gl.b(gmVar.f31051a);
                bVar2.f31038a = new gl.a(enumC0040a, i16, str3, 1);
                gmVar.f31052b.a(bVar2);
            }
        };
        this.f32303o = bVar;
        this.f32304p = new NetStatusListener() { // from class: com.tencent.mapsdk.internal.qa.2
            @Override // com.tencent.map.tools.net.NetStatusListener
            public final void onConnect(int i16, int i17) {
                LogUtil.b(kx.f31649l, "NetStatusListener onConnect .. type:" + i16 + " signalLevel:" + i17);
                if (qa.this.f32293e.f32937d) {
                    LogUtil.b(kx.f31649l, "NetStatusListener refresh WorldAuth");
                    new qc(qa.this.f32297i.getContext(), qa.this.f32299k, qa.this).execute(new Object[0]);
                    NetManager.getInstance().removeNetStatusListener(this);
                }
            }

            @Override // com.tencent.map.tools.net.NetStatusListener
            public final void onLost(int i16) {
                LogUtil.b(kx.f31649l, "NetStatusListener onLost .. reason:".concat(String.valueOf(i16)));
            }
        };
        Context context = bgVar.f30344c;
        this.f32292d = bgVar.f30343b;
        this.f32293e = bgVar.f30343b.f33611j;
        bk bkVar = bgVar.f30345d;
        this.f32290a = bkVar;
        this.f32294f = bgVar.f30346e;
        this.f32295g = bgVar.f30347f;
        this.f32296h = bgVar.f30348g;
        this.f32297i = bgVar.f30343b.f33689as;
        so soVar = bgVar.f30343b.f33611j.f32935b;
        this.f32299k = soVar;
        this.f32291b = new CopyOnWriteArrayList();
        if (bgVar.f30343b == null || bgVar.f30343b.M() == null) {
            str = "";
            str2 = str;
        } else {
            String subKey = bgVar.f30343b.M().getSubKey();
            String subId = bgVar.f30343b.M().getSubId();
            this.f32301m = new WeakReference<>(bgVar.f30343b.M().getOnAuthCallback());
            str = subKey;
            str2 = subId;
        }
        this.f32298j = new qf(context, bgVar, str);
        this.f32291b.add(new qb(bkVar.f30422i, str, str2, this, this.f32291b));
        this.f32291b.add(new qc(context, soVar, this));
        a(bVar);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.OnAuthResultCallback
    public final void onAuthFail(int i16, String str) {
        WeakReference<TencentMap.OnAuthResultCallback> weakReference = this.f32301m;
        if (weakReference != null && weakReference.get() != null) {
            this.f32301m.get().onAuthFail(i16, str);
        }
        Iterator<b> it = this.f32302n.keySet().iterator();
        while (it.hasNext()) {
            it.next().a(i16, str);
        }
        int i17 = 0;
        for (int i18 = 0; i18 < this.f32291b.size(); i18++) {
            if (this.f32291b.get(i18) instanceof qb) {
                i17++;
            }
        }
        LogUtil.a(b()).e(la.a.f31701d, "retry count: " + i17 + ", code: " + i16 + ", message: " + str);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.OnAuthResultCallback
    public final void onAuthSuccess() {
        WeakReference<TencentMap.OnAuthResultCallback> weakReference = this.f32301m;
        if (weakReference != null && weakReference.get() != null) {
            this.f32301m.get().onAuthSuccess();
        }
        LogUtil.a(b()).c(la.a.f31701d, "onAuthSuccess");
    }

    private void a(a aVar, TencentMapOptions tencentMapOptions) {
        this.f32290a.a(aVar, tencentMapOptions);
    }

    private void d() {
        ne neVar;
        lb.a(la.Y, b());
        Iterator<AsyncTask> it = this.f32291b.iterator();
        while (it.hasNext()) {
            it.next().execute(new Object[0]);
        }
        tr trVar = this.f32292d;
        if (trVar == null || (neVar = trVar.f33689as) == null) {
            return;
        }
        neVar.f30440e.s().a();
    }

    public final void b(b bVar) {
        this.f32302n.remove(bVar);
    }

    @Override // com.tencent.mapsdk.internal.qb.c
    public final void c() {
        ne neVar;
        tr trVar = this.f32292d;
        if (trVar == null || (neVar = trVar.f33689as) == null) {
            return;
        }
        neVar.f30440e.s().a();
    }

    public final void a(b bVar) {
        this.f32302n.put(bVar, Boolean.TRUE);
    }

    public final int b() {
        ne neVar = this.f32297i;
        if (neVar != null) {
            return neVar.N;
        }
        return -1;
    }

    private void a(qb.b bVar) {
        Iterator<b> it = this.f32302n.keySet().iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
    }

    private void a(int i16, String str) {
        Iterator<b> it = this.f32302n.keySet().iterator();
        while (it.hasNext()) {
            it.next().a(i16, str);
        }
    }

    private void a(JSONArray jSONArray, fx fxVar) throws SecurityException {
        List<rq> listA;
        rr rrVar = this.f32294f;
        if (rrVar == null) {
            return;
        }
        String strA = rrVar.f32690e.a(er.A);
        if (jSONArray != null && (listA = rr.a(jSONArray)) != null) {
            synchronized (rrVar.f32689d) {
                rrVar.f32688c.clear();
                rrVar.f32688c.addAll(listA);
            }
            if (!jSONArray.toString().equals(strA)) {
                rrVar.f32690e.a();
                rrVar.f32690e.a(er.A, jSONArray.toString());
            }
        }
        ac acVar = this.f32292d.f33615n;
        if (acVar != null) {
            if (fxVar != null) {
                acVar.f30212b = fxVar;
                LogUtil.b(kx.f31644g, "IndoorAuth:".concat(String.valueOf(fxVar)));
                acVar.f30211a.a(er.B, fxVar.f30934c);
                acVar.f30211a.a(er.C, fxVar.f30935d);
                JSONArray jSONArray2 = fxVar.f30936e;
                if (jSONArray2 != null) {
                    acVar.f30211a.a(er.D, jSONArray2.toString());
                }
                VectorMap vectorMap = acVar.f30214d;
                if (vectorMap != null) {
                    vectorMap.a(acVar.c());
                    if (acVar.c() == 1) {
                        acVar.f30214d.a(acVar.d());
                    }
                }
            } else {
                acVar.f30211a.a(new String[]{er.B, er.C, er.D});
            }
            if (acVar.f30212b == null) {
                acVar.f30212b = new fx();
            }
            ko.a(acVar.new AnonymousClass2());
        }
        qf qfVar = this.f32298j;
        String strA2 = this.f32294f.a();
        String strA3 = qfVar.a();
        if (qf.f32349e.containsKey(strA3)) {
            qfVar.a(strA3, qfVar.f32354f);
            return;
        }
        qfVar.a(strA3, qfVar.f32354f);
        WeakReference<bg> weakReference = qfVar.f32354f;
        if (weakReference != null && weakReference.get() != null && qfVar.f32354f.get().f30343b != null) {
            int i16 = qfVar.f32354f.get().f30343b.f30456f;
            LogUtil.a(i16).b(la.a.f31702e, "map config check update, styleIds: " + strA2 + ", indoorAuth: " + fxVar);
            lb.a(la.Z, i16);
        }
        ko.b(new qf.a(qfVar, strA2, fxVar));
    }

    public final void a() {
        if (this.f32291b != null) {
            for (int i16 = 0; i16 < this.f32291b.size(); i16++) {
                AsyncTask asyncTask = this.f32291b.get(i16);
                if (asyncTask instanceof qb) {
                    ((qb) asyncTask).f32308b.removeCallbacksAndMessages(null);
                }
                asyncTask.cancel(true);
            }
            this.f32291b.clear();
        }
        b(this.f32303o);
        this.f32291b = null;
        this.f32300l = true;
        if (this.f32292d.M() != null) {
            this.f32292d.M().setOnAuthCallback(null);
        }
        NetManager.getInstance().removeNetStatusListener(this.f32304p);
    }

    @Override // com.tencent.mapsdk.internal.qc.a
    public final void a(qc.b bVar, so soVar) {
        if (this.f32292d == null || soVar == null) {
            return;
        }
        boolean z16 = bVar == qc.b.SUCCESS_UPGRADED;
        LogUtil.b(kx.f31649l, "onWorldConfigUpdate isUpdated: " + bVar + " config:" + soVar);
        this.f32292d.a(z16, soVar.c());
        if (z16) {
            this.f32293e.a();
        }
        this.f32293e.f32937d = true;
        if (bVar == qc.b.FAIL_NET) {
            NetManager.getInstance().addNetStatusListener(this.f32304p);
        }
    }

    @Override // com.tencent.mapsdk.internal.qb.c
    public final void a(qb.b bVar, JSONObject jSONObject) throws SecurityException {
        JSONArray jSONArray;
        fx fxVar;
        List<rq> listA;
        if (this.f32300l) {
            return;
        }
        LogUtil.a(b()).c(la.a.f31701d, "onAuthResult: ".concat(String.valueOf(jSONObject)));
        if (hn.f31248i == 0) {
            Iterator<b> it = this.f32302n.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(bVar);
            }
        }
        if (bVar != null) {
            jSONArray = bVar.f32324b;
            fxVar = bVar.f32323a;
            qg qgVar = bVar.f32326d;
            if (qgVar != null) {
                qh qhVar = this.f32295g;
                if (qgVar != null && qgVar.f32363a) {
                    qhVar.f32369b.clear();
                    qhVar.f32369b.addAll(qgVar.f32364b);
                    qhVar.a();
                }
            }
        } else {
            jSONArray = null;
            fxVar = null;
        }
        rr rrVar = this.f32294f;
        if (rrVar != null) {
            String strA = rrVar.f32690e.a(er.A);
            if (jSONArray != null && (listA = rr.a(jSONArray)) != null) {
                synchronized (rrVar.f32689d) {
                    rrVar.f32688c.clear();
                    rrVar.f32688c.addAll(listA);
                }
                if (!jSONArray.toString().equals(strA)) {
                    rrVar.f32690e.a();
                    rrVar.f32690e.a(er.A, jSONArray.toString());
                }
            }
            ac acVar = this.f32292d.f33615n;
            if (acVar != null) {
                if (fxVar != null) {
                    acVar.f30212b = fxVar;
                    LogUtil.b(kx.f31644g, "IndoorAuth:".concat(String.valueOf(fxVar)));
                    acVar.f30211a.a(er.B, fxVar.f30934c);
                    acVar.f30211a.a(er.C, fxVar.f30935d);
                    JSONArray jSONArray2 = fxVar.f30936e;
                    if (jSONArray2 != null) {
                        acVar.f30211a.a(er.D, jSONArray2.toString());
                    }
                    VectorMap vectorMap = acVar.f30214d;
                    if (vectorMap != null) {
                        vectorMap.a(acVar.c());
                        if (acVar.c() == 1) {
                            acVar.f30214d.a(acVar.d());
                        }
                    }
                } else {
                    acVar.f30211a.a(new String[]{er.B, er.C, er.D});
                }
                if (acVar.f30212b == null) {
                    acVar.f30212b = new fx();
                }
                ko.a(acVar.new AnonymousClass2());
            }
            qf qfVar = this.f32298j;
            String strA2 = this.f32294f.a();
            String strA3 = qfVar.a();
            if (qf.f32349e.containsKey(strA3)) {
                qfVar.a(strA3, qfVar.f32354f);
            } else {
                qfVar.a(strA3, qfVar.f32354f);
                WeakReference<bg> weakReference = qfVar.f32354f;
                if (weakReference != null && weakReference.get() != null && qfVar.f32354f.get().f30343b != null) {
                    int i16 = qfVar.f32354f.get().f30343b.f30456f;
                    LogUtil.a(i16).b(la.a.f31702e, "map config check update, styleIds: " + strA2 + ", indoorAuth: " + fxVar);
                    lb.a(la.Z, i16);
                }
                ko.b(new qf.a(qfVar, strA2, fxVar));
            }
        }
        ne neVar = this.f32297i;
        if (neVar != null && bVar != null) {
            int i17 = bVar.f32327e;
            if (i17 != sa.f32734d && i17 != sa.f32735e) {
                neVar.i(false);
            } else {
                neVar.i(true);
            }
            qu quVar = this.f32296h;
            boolean z16 = bVar.f32328f;
            if (qu.a()) {
                quVar.f32502b = z16;
                quVar.f32501a.a(er.E, z16);
                quVar.f32503c.i().c(quVar.f32502b);
            } else {
                quVar.f32503c.i().c(false);
            }
            ee eeVar = (ee) this.f32297i.getMapComponent(ee.class);
            if (eeVar != null) {
                eeVar.a(bVar.f32325c);
            }
        }
        lb.c(la.Y, b());
    }
}
