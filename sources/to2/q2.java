package to2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.tav.coremedia.TimeUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import sf2.j5;
import wq4.i52;
import wq4.r22;

/* loaded from: classes9.dex */
public final class q2 extends d05.o0 {

    /* renamed from: e */
    public final ConcurrentHashMap f366339e = new ConcurrentHashMap();

    /* renamed from: f */
    public final ConcurrentHashMap f366340f = new ConcurrentHashMap();

    /* renamed from: g */
    public final ConcurrentHashMap f366341g = new ConcurrentHashMap();

    /* renamed from: h */
    public final HashMap f366342h = new HashMap();

    /* renamed from: i */
    public int f366343i = ((Number) a20.f118939a.u0().p()).intValue();

    public q2() {
        oh5.h.a(p2.f366330d);
    }

    public static void F3(q2 q2Var, int i16, int i17, int i18, ArrayList lastDataList, ArrayList lastSectionDataList, com.tencent.mm.protobuf.g gVar, boolean z16, int i19, r22 r22Var, int i26, Object obj) {
        if ((i26 & 16) != 0) {
            lastSectionDataList = new ArrayList();
        }
        if ((i26 & 32) != 0) {
            gVar = null;
        }
        if ((i26 & 64) != 0) {
            z16 = false;
        }
        if ((i26 & 128) != 0) {
            i19 = 0;
        }
        if ((i26 & 256) != 0) {
            r22Var = null;
        }
        q2Var.getClass();
        kotlin.jvm.internal.o.g(lastDataList, "lastDataList");
        kotlin.jvm.internal.o.g(lastSectionDataList, "lastSectionDataList");
        a20 a20Var = a20.f118939a;
        q2Var.f366343i = ((Number) a20Var.u0().p()).intValue();
        a20Var.n1();
        Iterator it = lastDataList.iterator();
        while (it.hasNext()) {
            j5 j5Var = (j5) it.next();
            if (j5Var instanceof BaseFinderFeed) {
                ((BaseFinderFeed) j5Var).I0();
            }
        }
        l2 l2VarB3 = q2Var.B3(i16);
        l2VarB3.f366288c = i17;
        l2VarB3.f366289d = i18;
        l2VarB3.f366287b = lastDataList;
        l2VarB3.f366291f = (lastDataList.isEmpty() && lastSectionDataList.isEmpty()) ? n2.f366309e : n2.f366308d;
        l2VarB3.f366292g = gVar;
        l2VarB3.f366293h = z16;
        l2VarB3.f366294i = i19;
        l2VarB3.f366295j = r22Var;
        com.tencent.mm.sdk.platformtools.m2.j("NearbyLivePreloadCacheVM", "[store] tabType=" + i16 + " lastExitPosition=" + i17 + " lastExitFromTopPx=" + i18 + " refreshState=" + l2VarB3.f366291f + " subTabId:" + i19 + "asyncLoadInfoConfig: " + r22Var + " current=" + qp4.m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, l2VarB3.f366290e / 1000), null);
    }

    public final String A3(i52 i52Var, i52 i52Var2) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i52Var != null ? Integer.valueOf(i52Var.getInteger(0)) : "");
        sb6.append('_');
        sb6.append(i52Var2 != null ? Integer.valueOf(i52Var2.getInteger(0)) : "");
        return sb6.toString();
    }

    public final l2 B3(int i16) {
        Integer numValueOf = Integer.valueOf(i16);
        ConcurrentHashMap concurrentHashMap = this.f366339e;
        if (concurrentHashMap.get(numValueOf) == null) {
            concurrentHashMap.put(Integer.valueOf(i16), new l2(i16));
        }
        Object obj = concurrentHashMap.get(Integer.valueOf(i16));
        kotlin.jvm.internal.o.d(obj);
        return (l2) obj;
    }

    public final m2 C3(int i16) {
        ConcurrentHashMap concurrentHashMap = this.f366340f;
        if (concurrentHashMap.get(Integer.valueOf(i16)) == null) {
            concurrentHashMap.put(Integer.valueOf(i16), new m2(i16));
        }
        Object obj = concurrentHashMap.get(Integer.valueOf(i16));
        kotlin.jvm.internal.o.d(obj);
        return (m2) obj;
    }

    public final boolean D3(int i16) {
        l2 l2VarB3 = B3(i16);
        n2 n2Var = l2VarB3.f366291f;
        com.tencent.mm.sdk.platformtools.m2.j("NearbyLivePreloadCacheVM", "isAutoRefresh " + n2Var + " tabType: " + i16, null);
        if (n2Var == n2.f366309e) {
            return true;
        }
        if (n2Var == n2.f366308d || n2Var == n2.f366311g) {
            if (System.currentTimeMillis() - l2VarB3.f366290e > this.f366343i) {
                l2VarB3.f366291f = n2.f366310f;
                return true;
            }
        } else if (n2Var == n2.f366310f) {
            return true;
        }
        l2VarB3.f366291f = n2.f366311g;
        return false;
    }

    public final void E3(int i16) {
        l2 l2VarB3 = B3(i16);
        l2VarB3.f366291f = n2.f366308d;
        l2VarB3.f366290e = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("NearbyLivePreloadCacheVM", "[markUnFocusTabType] tabType=" + i16, null);
    }
}
