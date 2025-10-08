package r61;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import ph5.n0;

/* loaded from: classes8.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ List f342746d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(List list) {
        super(2);
        this.f342746d = list;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.plugin.appbrand.networking.p pVar = (com.tencent.mm.plugin.appbrand.networking.p) obj2;
        m2.j("MicroMsg.AppBrand.JsApiOperateRealtimeReport.RealtimeReportQueue", "onCgiBack, isSucceed:" + zBooleanValue + ", exception:" + pVar, null);
        WeakHashMap weakHashMap = new WeakHashMap();
        List<x> list = this.f342746d;
        if (zBooleanValue) {
            for (x xVar : list) {
                com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) xVar.f342810e.get();
                if (yVar != null) {
                    LinkedList linkedList = (LinkedList) weakHashMap.get(yVar);
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        weakHashMap.put(yVar, linkedList);
                    }
                    linkedList.addLast(xVar);
                }
                m mVar = new m();
                mVar.b((com.tencent.mm.plugin.appbrand.y) xVar.f342810e.get());
                mVar.f342789f = xVar.f342806a;
                mVar.f342790g = xVar.f342807b;
                k kVar = xVar.f342809d;
                kotlin.jvm.internal.o.g(kVar, "<set-?>");
                mVar.f342791h = kVar;
                mVar.f342792i = TimeUnit.MILLISECONDS.toSeconds(e0.f342757c);
                mVar.f342793j = xVar.f342812g - 1;
                mVar.f342794k = l.f342780f;
                mVar.a();
            }
            e0 e0Var = e0.f342755a;
            ((q91.c) e0Var.c()).b(1074L, 2L, list.size());
            e0Var.c().a(1074L, 5L);
        } else {
            int i16 = 0;
            for (x xVar2 : list) {
                if (e0.f342760f.b(xVar2)) {
                    i16++;
                } else {
                    WeakReference weakReference = xVar2.f342810e;
                    com.tencent.mm.plugin.appbrand.y yVar2 = (com.tencent.mm.plugin.appbrand.y) weakReference.get();
                    if (yVar2 != null) {
                        LinkedList linkedList2 = (LinkedList) weakHashMap.get(yVar2);
                        if (linkedList2 == null) {
                            linkedList2 = new LinkedList();
                            weakHashMap.put(yVar2, linkedList2);
                        }
                        linkedList2.addLast(xVar2);
                    }
                    m mVar2 = new m();
                    mVar2.b((com.tencent.mm.plugin.appbrand.y) weakReference.get());
                    mVar2.f342789f = xVar2.f342806a;
                    mVar2.f342790g = xVar2.f342807b;
                    k kVar2 = xVar2.f342809d;
                    kotlin.jvm.internal.o.g(kVar2, "<set-?>");
                    mVar2.f342791h = kVar2;
                    mVar2.f342792i = TimeUnit.MILLISECONDS.toSeconds(e0.f342757c);
                    mVar2.f342793j = xVar2.f342812g - 1;
                    mVar2.f342794k = l.f342781g;
                    mVar2.a();
                }
            }
            if (i16 > 0) {
                ((q91.c) e0.f342755a.c()).b(1074L, 0L, i16);
            }
        }
        Set<Map.Entry> setEntrySet = weakHashMap.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            com.tencent.mm.plugin.appbrand.jsapi.l lVar = (com.tencent.mm.plugin.appbrand.jsapi.l) entry.getKey();
            if (lVar != null && lVar.isRunning()) {
                i iVar = new i();
                iVar.u(lVar);
                HashMap map = new HashMap();
                map.put("errcode", Integer.valueOf(zBooleanValue ? 0 : com.tencent.mm.plugin.appbrand.networking.o.SERVER == (pVar != null ? pVar.f81142d : null) ? pVar.f81143e : -9999));
                map.put("errmsg", pVar != null ? pVar.f81144f : null);
                Object value = entry.getValue();
                kotlin.jvm.internal.o.f(value, "<get-value>(...)");
                Iterable iterable = (Iterable) value;
                ArrayList arrayList = new ArrayList(ph5.d0.q(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((x) it.next()).f342808c.length()));
                }
                map.put("dataSize", Long.valueOf(n0.H0(arrayList)));
                Object value2 = entry.getValue();
                kotlin.jvm.internal.o.f(value2, "<get-value>(...)");
                Iterable iterable2 = (Iterable) value2;
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(iterable2, 10));
                Iterator it5 = iterable2.iterator();
                while (it5.hasNext()) {
                    arrayList2.add(Integer.valueOf(((x) it5.next()).f342806a));
                }
                map.put("idList", new JSONArray((Collection) n0.Q0(arrayList2)));
                iVar.t(map);
                iVar.m();
            }
        }
        return oh5.f0.f319900a;
    }
}
