package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class p5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f77618a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f77619b;

    public p5(List list, com.tencent.mm.ipcinvoker.r rVar) {
        this.f77618a = list;
        this.f77619b = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        int iIntValue;
        LinkedList session_info_list = ((ew2.g) ((com.tencent.mm.modelbase.f) obj).f66523d).f224376d;
        kotlin.jvm.internal.o.f(session_info_list, "session_info_list");
        ArrayList arrayList = new ArrayList();
        Iterator it = session_info_list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if ((((ew2.o) next).f224396m == 1 ? 1 : 0) != 0) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(((ew2.o) it5.next()).f224390d);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : this.f77618a) {
            Object obj3 = ((Map) obj2).get("sessionId");
            kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.String");
            if (arrayList2.contains((String) obj3)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(ph5.d0.q(arrayList3, 10));
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            Object obj4 = ((Map) it6.next()).get("unreadCount");
            kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type kotlin.Int");
            arrayList4.add(Integer.valueOf(((Integer) obj4).intValue()));
        }
        if (!arrayList4.isEmpty()) {
            Iterator it7 = arrayList4.iterator();
            if (!it7.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object next2 = it7.next();
            while (it7.hasNext()) {
                next2 = Integer.valueOf(((Number) next2).intValue() + ((Number) it7.next()).intValue());
            }
            iIntValue = ((Number) next2).intValue();
        }
        String.valueOf(iIntValue);
        JsApiGamelifeManager$GetGameLifeRedCountData jsApiGamelifeManager$GetGameLifeRedCountData = new JsApiGamelifeManager$GetGameLifeRedCountData(iIntValue, "get redcount", true);
        com.tencent.mm.ipcinvoker.r rVar = this.f77619b;
        if (rVar == null) {
            return null;
        }
        rVar.a(jsApiGamelifeManager$GetGameLifeRedCountData);
        return oh5.f0.f319900a;
    }
}
