package mh2;

import android.content.Intent;
import android.os.Looper;
import android.util.SparseArray;
import androidx.lifecycle.c1;
import com.google.android.gms.common.util.GmsVersion;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import d05.u;
import dz0.w6;
import fk2.f3;
import iw1.f0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.o;
import nt0.kc;
import o32.g;
import oh2.e;
import oh2.h;
import oh5.n;
import pp2.z8;
import to2.l2;
import to2.n2;
import to2.q2;
import v00.s;
import vf2.n0;
import wq4.al2;
import wq4.i52;
import wq4.nk2;
import x52.c2;
import x52.nl;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: b */
    public static h f304979b;

    /* renamed from: h */
    public static Runnable f304985h;

    /* renamed from: a */
    public static final d f304978a = new d();

    /* renamed from: c */
    public static final HashMap f304980c = new HashMap();

    /* renamed from: d */
    public static final LinkedList f304981d = new LinkedList();

    /* renamed from: e */
    public static final LinkedList f304982e = new LinkedList();

    /* renamed from: f */
    public static final SparseArray f304983f = new SparseArray();

    /* renamed from: g */
    public static final q3 f304984g = new q3(Looper.getMainLooper());

    public final int a(int i16) {
        Integer num = (Integer) f304983f.get(i16);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public final boolean b() {
        nl nlVar = nl.f420402a;
        return ((Number) ((g) ((n) nl.S0).getValue()).p()).intValue() == 1;
    }

    public final e c(i52 tabInfo) {
        o.g(tabInfo, "tabInfo");
        return (e) f304980c.get(Integer.valueOf(tabInfo.getInteger(0)));
    }

    public final e d(int i16, int i17, int i18) {
        i52 i52Var = new i52();
        i52Var.set(0, Integer.valueOf(i17));
        e eVarC = c(i52Var);
        if (eVarC == null || eVarC.f319601o != i16 || eVarC.f319603q != i18) {
            i52 i52Var2 = new i52();
            i52Var2.set(0, Integer.valueOf(i17));
            return new e(i16, i52Var2, i18);
        }
        m2.j("NearbyPreloadManager", "getTargetNearbyLiveSquareTabPagePreload return map cache tabId: " + i17, null);
        return eVarC;
    }

    public final boolean e() {
        c2 c2Var = c2.f420104a;
        return ((Number) ((g) ((n) c2.A).getValue()).p()).intValue() == 1;
    }

    public final void f(al2 contextObj, i52 i52Var) {
        o.g(contextObj, "contextObj");
        StringBuilder sb6 = new StringBuilder("onFirstPageRender tab:[");
        sb6.append(i52Var != null ? Integer.valueOf(i52Var.getInteger(0)) : null);
        sb6.append(", ");
        sb6.append(i52Var != null ? i52Var.getString(1) : null);
        sb6.append(']');
        m2.j("NearbyPreloadManager", sb6.toString(), null);
        if (!b()) {
            m2.s("NearbyPreloadManager", "onFirstPageRender return for enableNearbyLivePagesPreload:" + b(), null);
            return;
        }
        if (i52Var != null) {
            LinkedList linkedList = f304982e;
            if (linkedList.size() == 0) {
                LinkedList linkedList2 = f304981d;
                Runnable runnable = f304985h;
                q3 q3Var = f304984g;
                if (runnable != null) {
                    q3Var.removeCallbacks(runnable);
                    f304985h = null;
                }
                a aVar = new a(contextObj, linkedList2);
                f304985h = aVar;
                q3Var.postDelayed(aVar, 700L);
            }
            Iterator it = linkedList.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                } else {
                    if (((i52) it.next()).getInteger(0) == i52Var.getInteger(0)) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            if (i16 == -1) {
                linkedList.add(i52Var);
                return;
            }
            m2.s("NearbyPreloadManager", "onFirstPageRender return for tab page rendered tab:[" + i52Var.getInteger(0) + ", " + i52Var.getString(1) + ']', null);
        }
    }

    public final void g() {
        m2.j("NearbyPreloadManager", "release", null);
        f304984g.removeCallbacks(f304985h);
        f304985h = null;
        h hVar = f304979b;
        if (hVar != null) {
            hVar.i();
        }
        HashMap map = f304980c;
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((e) ((Map.Entry) it.next()).getValue()).i();
        }
        map.clear();
        f304982e.clear();
        f304981d.clear();
    }

    public final void h(Intent intent, int i16, int i17) {
        o.g(intent, "intent");
        int i18 = GmsVersion.VERSION_V5 + i16;
        e eVarD = d(i18, i16, i17);
        eVarD.k();
        al2 al2Var = new al2();
        eVarD.f319604r = al2Var;
        StringBuilder sb6 = new StringBuilder();
        n0 n0Var = n0.f381356a;
        sb6.append(n0Var.d());
        sb6.append('-');
        sb6.append(kc.c());
        al2Var.set(2, sb6.toString());
        al2 al2Var2 = eVarD.f319604r;
        if (al2Var2 == null) {
            o.o("contextObj");
            throw null;
        }
        al2Var2.set(5, Integer.valueOf(n0Var.a()));
        al2 al2Var3 = eVarD.f319604r;
        if (al2Var3 == null) {
            o.o("contextObj");
            throw null;
        }
        String stringExtra = intent.getStringExtra("key_context_id");
        if (stringExtra == null) {
            stringExtra = ((f3) bv4.n0.c(f3.class)).je();
        }
        al2Var3.set(1, stringExtra);
        al2 al2Var4 = eVarD.f319604r;
        if (al2Var4 == null) {
            o.o("contextObj");
            throw null;
        }
        String strYa = ((by1.g) ((f0) bv4.n0.c(f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        al2Var4.set(0, strYa);
        al2 al2Var5 = eVarD.f319604r;
        if (al2Var5 == null) {
            o.o("contextObj");
            throw null;
        }
        al2Var5.set(9, "");
        al2 al2Var6 = eVarD.f319604r;
        if (al2Var6 == null) {
            o.o("contextObj");
            throw null;
        }
        al2Var6.set(11, "");
        al2 al2Var7 = eVarD.f319604r;
        if (al2Var7 == null) {
            o.o("contextObj");
            throw null;
        }
        al2Var7.set(12, "");
        eVarD.h();
        f304980c.put(Integer.valueOf(i16), eVarD);
        m2.j("NearbyPreloadManager", "startRedDot preload PagePreloadMap commentScene: " + i18 + " TabId: " + i16 + " memoryType: " + (i16 + 1005000 + a(i16)), null);
    }

    public final void i(al2 contextObj, i52 i52Var, int i16, String str) {
        oh5.f0 f0Var;
        if (i52Var != null) {
            d dVar = f304978a;
            int iA = dVar.a(i52Var.getInteger(0));
            e eVarD = dVar.d(iA, i52Var.getInteger(0), i16);
            o.g(contextObj, "contextObj");
            eVarD.k();
            eVarD.f319604r = contextObj;
            eVarD.h();
            StringBuilder sb6 = new StringBuilder("startLiveSquareTabPagePreload PagePreloadMap commentScene ");
            sb6.append(iA);
            sb6.append(" TabId: ");
            sb6.append(i52Var.getInteger(0));
            sb6.append(" Tabname: ");
            sb6.append(i52Var.getString(1));
            sb6.append(" memoryType: ");
            int integer = i52Var.getInteger(0);
            sb6.append(integer + 1005000 + dVar.a(integer));
            m2.j("NearbyPreloadManager", sb6.toString(), null);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s("NearbyPreloadManager", "startLiveSquareTabPagePreload " + str + " return for null", null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(Intent intent) {
        int integer;
        int integer2;
        oh5.g gVar = a20.Y3;
        int i16 = 0;
        if ((((Number) ((g) ((n) gVar).getValue()).p()).intValue() == 1) != true) {
            StringBuilder sb6 = new StringBuilder("startPreloadForFindPageRedDot return for enableRedHotStartPreload:");
            sb6.append(((Number) ((g) ((n) gVar).getValue()).p()).intValue() == 1);
            m2.s("NearbyPreloadManager", sb6.toString(), null);
            return;
        }
        g();
        z8 z8VarKe = ((w6) bv4.n0.c(w6.class)).ke();
        String str = g12.g.f235098a.b() ? "FinderLiveEntrance" : "NearbyEntrance";
        ra raVarI0 = z8VarKe.I0(str);
        long j16 = 0;
        if (raVarI0 == null || raVarI0.P0(str) == null || raVarI0.field_ctrInfo.f404135e != 16) {
            integer = 0;
            integer2 = 0;
        } else {
            z8VarKe.a0(raVarI0);
            nk2 nk2Var = raVarI0.N;
            int integer3 = nk2Var.getInteger(12);
            integer = nk2Var.getInteger(17);
            integer2 = nk2Var.getInteger(13);
            long j17 = nk2Var.getLong(3);
            int i17 = integer3 == 0 ? 88890 : integer3;
            n0.f381359d.remove(94);
            u uVar = u.f207372a;
            c1 c1VarA = uVar.e(w6.class).a(q2.class);
            o.f(c1VarA, "get(...)");
            int iGa = ((s) ((bc.n) bv4.n0.c(bc.n.class))).ga(94, i17);
            int i18 = 1005000 + i17 + iGa;
            l2 l2VarB3 = ((q2) uVar.e(w6.class).a(q2.class)).B3(i18);
            l2VarB3.f366291f = n2.f366309e;
            l2VarB3.f366290e = 0L;
            l2VarB3.f366294i = 0;
            m2.j("PreloadCacheManager", "resetFirstPage memoryCacheFlag:" + i18, null);
            m2.j("NearbyPreloadManager", "resetTargetTabCache tabId:" + i17 + " commentScene: " + iGa + " memoryCacheFlag: " + i18, null);
            i16 = integer3;
            j16 = j17;
        }
        if (i16 != 0 && integer != 0) {
            k(intent);
            h(intent, i16, 11);
            m2.j("NearbyPreloadManager", "startPreloadForFindPageRedDot preLoad:" + integer + " targetTabId:" + i16, null);
        }
        if (integer2 == 1) {
            cg2.e.f23654a.c(null, j16, "", false, 94, null);
        }
        m2.j("NearbyPreloadManager", "startPreloadForFindPageRedDot checkEnterTargetLiveRoom enterLiveAction:" + integer2 + " targetObjectId:" + j16, null);
    }

    public final void k(Intent intent) {
        o.g(intent, "intent");
        oh5.g gVar = a20.Z3;
        if (!(((Number) ((g) ((n) gVar).getValue()).p()).intValue() == 1)) {
            StringBuilder sb6 = new StringBuilder("startPreloadSquareTabs return for enableNearbySquareTabsPreload:");
            sb6.append(((Number) ((g) ((n) gVar).getValue()).p()).intValue() == 1);
            m2.s("NearbyPreloadManager", sb6.toString(), null);
            return;
        }
        c cVar = new c(intent);
        h hVar = f304979b;
        if (hVar != null) {
            int iOrdinal = hVar.f319598n.ordinal();
            if (iOrdinal == 1) {
                hVar.f(new b(cVar));
                return;
            } else if (iOrdinal == 5 && hVar.e() != null) {
                m2.j("NearbyPreloadManager", "startPreloadSquareTabs hit requestCache", null);
                return;
            }
        }
        cVar.invoke(FlattProperty.PROC_MM);
    }

    public final void l(Intent intent, int i16, int i17, String tabName) {
        o.g(intent, "intent");
        o.g(tabName, "tabName");
        m2.j("NearbyPreloadManager", "startSquareTabPagePreloadFromClick isEnableClickPreload: " + e(), null);
        if (e()) {
            qh2.s.f337091a.d(i17, i16 + 1001, tabName);
            h(intent, i16, i17);
        }
    }
}
