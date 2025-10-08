package com.tencent.mm.plugin.fts;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.SparseArray;
import bv4.n0;
import com.tencent.mm.autogen.events.ActivateEvent;
import com.tencent.mm.autogen.events.CheckLanguageChangeEvent;
import com.tencent.mm.autogen.mmdata.rpt.FTSBuildInfoReportStruct;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.fts.logic.c3;
import com.tencent.mm.plugin.fts.logic.e2;
import com.tencent.mm.plugin.fts.logic.j2;
import com.tencent.mm.plugin.fts.logic.m1;
import com.tencent.mm.plugin.fts.logic.s3;
import com.tencent.mm.plugin.fts.logic.v0;
import com.tencent.mm.plugin.fts.logic.x2;
import com.tencent.mm.plugin.fts.logic.z0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.DatabaseErrorHandler;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import nt0.lc;
import nt0.mc;
import rg0.j1;

@cv4.b
/* loaded from: classes9.dex */
public class d0 extends bv4.w implements es2.z {
    public static boolean B;
    public final LinkedList A;

    /* renamed from: f */
    public volatile o f129185f;

    /* renamed from: p */
    public final IListener f129192p;

    /* renamed from: q */
    public final u0 f129193q;

    /* renamed from: r */
    public final BroadcastReceiver f129194r;

    /* renamed from: s */
    public final ConcurrentHashMap f129195s;

    /* renamed from: t */
    public p f129196t;

    /* renamed from: u */
    public final SparseArray f129197u;

    /* renamed from: v */
    public final is2.g[] f129198v;

    /* renamed from: w */
    public final SparseArray f129199w;

    /* renamed from: x */
    public final SparseArray f129200x;

    /* renamed from: y */
    public final IListener f129201y;

    /* renamed from: z */
    public final HashSet f129202z;

    /* renamed from: d */
    public final t f129183d = new t();

    /* renamed from: e */
    public final t f129184e = new t();

    /* renamed from: g */
    public volatile boolean f129186g = false;

    /* renamed from: h */
    public volatile boolean f129187h = false;

    /* renamed from: i */
    public boolean f129188i = false;

    /* renamed from: m */
    public boolean f129189m = false;

    /* renamed from: n */
    public final DatabaseErrorHandler f129190n = new d0$$a(this);

    /* renamed from: o */
    public final lc f129191o = new e0(this);

    public d0() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f129192p = new IListener<ActivateEvent>(b0Var) { // from class: com.tencent.mm.plugin.fts.PluginFTS$2
            {
                this.__eventId = -1435144905;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ActivateEvent activateEvent = (ActivateEvent) iEvent;
                d0 d0Var = this.f129173d;
                d0Var.f129183d.a().c(activateEvent.f51310g.f212526a);
                d0Var.f129184e.a().c(activateEvent.f51310g.f212526a);
                d0Var.f129189m = !r4.f212526a;
                return false;
            }
        };
        this.f129193q = new f0(this);
        this.f129194r = new g0(this);
        this.f129195s = new ConcurrentHashMap();
        this.f129197u = new SparseArray();
        this.f129198v = new is2.g[]{null};
        this.f129199w = new SparseArray();
        this.f129200x = new SparseArray();
        this.f129201y = new IListener<CheckLanguageChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.fts.PluginFTS$6
            {
                this.__eventId = -1187832230;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                d0 d0Var = this.f129174d;
                d0Var.getClass();
                d0Var.f129183d.b(65536, new h0(d0Var));
                return false;
            }
        };
        this.f129202z = new HashSet();
        this.A = new LinkedList();
    }

    public static void aa(d0 d0Var) {
        d0Var.getClass();
        d0Var.cb(new ls2.i());
        d0Var.cb(new ls2.b());
        d0Var.cb(new ls2.d());
        d0Var.cb(new ls2.f());
        d0Var.cb(new ls2.g());
        d0Var.cb(new ls2.a());
        d0Var.cb(new ls2.h());
        d0Var.cb(new ls2.e());
    }

    public static void da(d0 d0Var) {
        d0Var.getClass();
        d0Var.hb(1, new c3());
        d0Var.hb(2, new v0());
        d0Var.hb(3, new e2());
        d0Var.hb(4, new z0());
        d0Var.hb(8, new j2());
        d0Var.hb(11, new com.tencent.mm.plugin.fts.logic.k());
        d0Var.hb(12, new x2());
        d0Var.hb(10000, new s3());
        d0Var.hb(14, new m1());
    }

    public static void fa(d0 d0Var) {
        ConcurrentHashMap concurrentHashMap = d0Var.f129195s;
        m2.j("MicroMsg.FTS.PluginFTS", "Create Index Storage %d", Integer.valueOf(concurrentHashMap.size()));
        LinkedList linkedList = new LinkedList();
        Iterator it = concurrentHashMap.values().iterator();
        while (it.hasNext()) {
            linkedList.add((es2.u) it.next());
        }
        Collections.sort(linkedList);
        for (int i16 = 0; i16 < linkedList.size(); i16++) {
            ((es2.u) linkedList.get(i16)).create();
        }
    }

    public static void ga(d0 d0Var) {
        d0Var.getClass();
        m2.j("MicroMsg.FTS.PluginFTS", "Create Native Logic", null);
        int i16 = 0;
        while (true) {
            SparseArray sparseArray = d0Var.f129200x;
            if (i16 >= sparseArray.size()) {
                return;
            }
            es2.w wVar = (es2.w) sparseArray.get(sparseArray.keyAt(i16));
            if (wVar != null) {
                try {
                    ((es2.b) wVar).f();
                } catch (Exception e16) {
                    String name = wVar.getName();
                    boolean z16 = x8.f182599a;
                    m2.e("MicroMsg.FTS.PluginFTS", "Create Native Logic name=%s \nexception=%s", name, c4.c(e16));
                }
            }
            i16++;
        }
    }

    public LinkedList Ba(HashSet hashSet, Context context, is2.j jVar, int i16) {
        is2.h hVar;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            is2.h hVar2 = (is2.h) this.f129197u.get(iIntValue);
            if (hVar2 != null) {
                linkedList2.add(hVar2);
            } else {
                for (zq.q qVar : ((zq.c) zq.g.f(is2.l.class)).all()) {
                    if (qVar.hasKey(Integer.valueOf(iIntValue)) && (hVar = (is2.h) qVar.get()) != null) {
                        linkedList2.add(hVar);
                    }
                }
            }
        }
        Collections.sort(linkedList2);
        Iterator it5 = linkedList2.iterator();
        while (it5.hasNext()) {
            linkedList.add(((is2.h) it5.next()).I0(context, jVar, i16));
        }
        return linkedList;
    }

    public final void Ca() {
        m2.j("MicroMsg.FTS.PluginFTS", "Destroy Native Logic", null);
        int i16 = 0;
        while (true) {
            SparseArray sparseArray = this.f129200x;
            if (i16 >= sparseArray.size()) {
                return;
            }
            es2.w wVar = (es2.w) sparseArray.get(sparseArray.keyAt(i16));
            if (wVar != null) {
                try {
                    ((es2.b) wVar).g();
                } catch (Exception e16) {
                    String name = wVar.getName();
                    boolean z16 = x8.f182599a;
                    m2.e("MicroMsg.FTS.PluginFTS", "Create Native Logic name=%s \nexception=%s", name, c4.c(e16));
                }
            }
            i16++;
        }
    }

    public void Db(int i16) {
        ConcurrentHashMap concurrentHashMap = this.f129195s;
        if (concurrentHashMap.containsKey(Integer.valueOf(i16))) {
            es2.u uVar = (es2.u) concurrentHashMap.get(Integer.valueOf(i16));
            try {
                uVar.destroy();
            } catch (Exception e16) {
                String name = uVar.getName();
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.FTS.PluginFTS", "Destroy Index Storage name=%s \nexception=%s", name, c4.c(e16));
            }
        }
        concurrentHashMap.remove(Integer.valueOf(i16));
    }

    public final void Fa() {
        m2.j("MicroMsg.FTS.PluginFTS", "Destroy Index Storage", null);
        for (es2.u uVar : this.f129195s.values()) {
            if (uVar != null) {
                uVar.destroy();
            }
        }
    }

    public void Hb(int i16) {
        synchronized (this.f129200x) {
            es2.w wVar = (es2.w) this.f129200x.get(i16);
            if (wVar != null) {
                try {
                    ((es2.b) wVar).g();
                } catch (Exception e16) {
                    boolean z16 = x8.f182599a;
                    m2.e("MicroMsg.FTS.PluginFTS", "Destroy Native Logic name=%s \nexception=%s", wVar.getName(), c4.c(e16));
                }
                this.f129200x.remove(i16);
            }
        }
    }

    public is2.g Ia() {
        is2.g[] gVarArr = this.f129198v;
        if (gVarArr[0] == null) {
            synchronized (gVarArr) {
                is2.g[] gVarArr2 = this.f129198v;
                if (gVarArr2[0] == null) {
                    gVarArr2[0] = new n();
                }
            }
        }
        return this.f129198v[0];
    }

    public void Jb(String str, fs2.w wVar, int i16) {
        if (Ra()) {
            SparseArray sparseArray = this.f129200x;
            if (sparseArray.indexOfKey(1) >= 0) {
                es2.w wVar2 = (es2.w) sparseArray.get(1);
                HashMap map = es2.n.f223678a;
                HashMap map2 = new HashMap();
                for (Map.Entry entry : es2.n.f223678a.entrySet()) {
                    map2.put((String) entry.getKey(), (String) entry.getValue());
                }
                wVar2.d(str, wVar, i16, map2);
            }
        }
    }

    public es2.u Ka(int i16) {
        return (es2.u) this.f129195s.get(Integer.valueOf(i16));
    }

    public es2.v Ma() {
        if (this.f129196t == null) {
            this.f129196t = new p();
        }
        return this.f129196t;
    }

    public void Mb(int i16) {
        j1.i();
        this.f129186g = x8.q1((Integer) j1.u().d().l(15, null)) != 0;
        if (this.f129186g) {
            m2.j("MicroMsg.FTS.PluginFTS", "waitAndStartDaemon user is initialized, source=%s", Integer.valueOf(i16));
        } else {
            j1.d().a(138, this.f129193q);
            m2.j("MicroMsg.FTS.PluginFTS", "waitAndStartDaemon wait for account initialized, source=%s", Integer.valueOf(i16));
        }
        if (this.f129187h) {
            m2.j("MicroMsg.FTS.PluginFTS", "waitAndStartDaemon plugin fts account init source=%s", Integer.valueOf(i16));
        } else {
            m2.j("MicroMsg.FTS.PluginFTS", "waitAndStartDaemon wait for plugin fts account init source=%s", Integer.valueOf(i16));
        }
        if (this.f129186g && this.f129187h) {
            m2.j("MicroMsg.FTS.PluginFTS", "startDaemon source=%s", Integer.valueOf(i16));
            t tVar = this.f129183d;
            if (!tVar.a().a()) {
                tVar.a().start();
                m2.j("MicroMsg.FTS.FTSTaskDaemon", "searchTaskThread start", null);
            }
            t tVar2 = this.f129184e;
            if (tVar2.a().a()) {
                return;
            }
            tVar2.a().start();
            m2.j("MicroMsg.FTS.FTSTaskDaemon", "searchTaskThread start", null);
        }
    }

    public js2.h Na(int i16) {
        js2.h hVar = (js2.h) this.f129199w.get(i16);
        if (hVar != null) {
            return hVar;
        }
        for (zq.q qVar : ((zq.c) zq.g.f(js2.i.class)).all()) {
            if (qVar.hasKey(Integer.valueOf(i16))) {
                return (js2.h) qVar.get();
            }
        }
        return null;
    }

    public c3 Pa() {
        c3 c3Var;
        synchronized (this.f129200x) {
            c3Var = (c3) this.f129200x.get(1);
        }
        return c3Var;
    }

    public boolean Ra() {
        return this.f129183d.a().a() && this.f129184e.a().a();
    }

    public void Sa() {
        int i16 = 0;
        while (true) {
            LinkedList linkedList = this.A;
            if (i16 >= linkedList.size()) {
                return;
            }
            m2.j("MicroMsg.FTS.PluginFTS", "lastIndexBuildContent[%d][%s]", Integer.valueOf(i16), (String) linkedList.get(i16));
            i16++;
        }
    }

    public void Ta(is2.h hVar) {
        try {
            this.f129197u.put(hVar.getType(), hVar);
        } catch (Exception unused) {
        }
    }

    public void cb(es2.u uVar) {
        this.f129195s.put(Integer.valueOf(uVar.getType()), uVar);
    }

    public void hb(int i16, es2.w wVar) {
        synchronized (this.f129200x) {
            this.f129200x.put(i16, wVar);
        }
    }

    public void lb(String str) {
        if (this.f129202z.add(str) && !B && j1.b().h() % 9 == 0) {
            FTSBuildInfoReportStruct fTSBuildInfoReportStruct = new FTSBuildInfoReportStruct();
            fTSBuildInfoReportStruct.f53361d = fTSBuildInfoReportStruct.b("Action", str, true);
            fTSBuildInfoReportStruct.f53362e = kc.c();
            fTSBuildInfoReportStruct.k();
        }
    }

    public void ma(fs2.c cVar) {
        t tVar = this.f129183d;
        if (cVar != null) {
            tVar.a().d(cVar);
        } else {
            tVar.getClass();
        }
        t tVar2 = this.f129184e;
        if (cVar != null) {
            tVar2.a().d(cVar);
        } else {
            tVar2.getClass();
        }
    }

    public fs2.c ob(int i16, fs2.t tVar) {
        if (!Ra()) {
            ((d0) ((es2.z) n0.c(es2.z.class))).lb("SearchButContextNotReady");
            g gVar = new g(-2, tVar);
            ot4.d.b(gVar, "FTSExceptionHandler");
            return gVar;
        }
        SparseArray sparseArray = this.f129200x;
        if (sparseArray.indexOfKey(i16) < 0) {
            ((d0) ((es2.z) n0.c(es2.z.class))).lb("SearchButNotFindSearchLogic");
            m2.e("MicroMsg.FTS.PluginFTS", "Not Found Search Logic, LogicArraySize=%d", Integer.valueOf(sparseArray.size()));
            g gVar2 = new g(-2, tVar);
            ot4.d.b(gVar2, "FTSExceptionHandler");
            return gVar2;
        }
        es2.w wVar = (es2.w) sparseArray.get(i16);
        if (((es2.b) wVar).f223646d) {
            return wVar.b(tVar);
        }
        ((d0) ((es2.z) n0.c(es2.z.class))).lb("SearchButLogicNotCreated");
        g gVar3 = new g(-2, tVar);
        ot4.d.b(gVar3, "FTSExceptionHandler");
        return gVar3;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        z7 z7VarA = z7.a(es2.d.f223671r);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!z7VarA.f199965f.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        b3 b3Var = a3.f199467a;
        z2 z2VarO = b3Var.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        Intent intentRegisterReceiver = com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
            this.f129188i = intExtra == 2 || intExtra == 5;
        } else {
            this.f129188i = false;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(this.f129194r, intentFilter);
        mc mcVarF = j1.f();
        lc lcVar = this.f129191o;
        if (mcVarF.f314334a) {
            m2.e("MicroMsg.UninitForUEH", "add , is running , forbid add", null);
        } else {
            ((HashSet) mcVarF.f314335b).add(lcVar);
        }
        this.f129192p.alive();
        this.f129201y.alive();
        j1.d().a(138, this.f129193q);
        this.f129183d.b(-131072, new j0(this));
        this.f129183d.b(-131071, new i0(this, null));
        this.f129183d.b(65536, new h0(this));
        this.f129187h = true;
        Mb(1);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        Ca();
        this.f129197u.clear();
        this.f129199w.clear();
        Fa();
        m2.j("MicroMsg.FTS.PluginFTS", "resetFTSTaskDaemon", null);
        t tVar = this.f129183d;
        tVar.a().b();
        tVar.a().quit();
        m2.j("MicroMsg.FTS.FTSTaskDaemon", "searchTaskThread quit", null);
        t tVar2 = this.f129184e;
        tVar2.a().b();
        tVar2.a().quit();
        m2.j("MicroMsg.FTS.FTSTaskDaemon", "searchTaskThread quit", null);
        sa();
        synchronized (this.f129198v) {
            is2.g gVar = this.f129198v[0];
            if (gVar != null) {
                ((n) gVar).c();
                this.f129198v[0] = null;
            }
        }
        try {
            com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(this.f129194r);
        } catch (Exception unused) {
        }
        this.f129192p.dead();
        this.f129201y.dead();
        j1.d().s(138, this.f129193q);
        mc mcVarF = j1.f();
        lc lcVar = this.f129191o;
        if (mcVarF.f314334a) {
            m2.e("MicroMsg.UninitForUEH", "remove , is running , forbid remove", null);
        } else {
            ((HashSet) mcVarF.f314335b).remove(lcVar);
        }
        this.f129186g = false;
        this.f129187h = false;
    }

    public final void sa() {
        if (this.f129185f != null) {
            try {
                this.f129185f.c();
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    public void sb(int i16, int i17, long j16, String str, String str2) {
        String str3 = String.format(Locale.CHINA, "type:%s subtype:%s entityId:%s auxIndex:%s content:%s", Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j16), str, str2);
        LinkedList linkedList = this.A;
        if (linkedList.size() > 5) {
            linkedList.removeFirst();
        }
        linkedList.addLast(str3);
    }

    public void vb(int i16) {
        try {
            this.f129197u.remove(i16);
        } catch (Exception unused) {
        }
    }

    public is2.k ya(int i16, Context context, is2.j jVar, int i17) {
        is2.h hVar = (is2.h) this.f129197u.get(i16);
        if (hVar != null) {
            return hVar.I0(context, jVar, i17);
        }
        for (zq.q qVar : ((zq.c) zq.g.f(is2.l.class)).all()) {
            if (qVar.hasKey(Integer.valueOf(i16))) {
                return ((is2.l) qVar.get()).I0(context, jVar, i17);
            }
        }
        return null;
    }
}
