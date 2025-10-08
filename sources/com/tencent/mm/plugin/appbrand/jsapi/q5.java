package com.tencent.mm.plugin.appbrand.jsapi;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/q5;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "Lcom/tencent/mm/plugin/appbrand/jsapi/JsApiGamelifeManager$GetGameLifeRedCountData;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes9.dex */
final class q5 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        ((g20.i) ((h20.i) bv4.n0.c(h20.i.class))).getClass();
        Cursor all = ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).ga().getAll();
        ArrayList arrayList = new ArrayList();
        all.moveToFirst();
        while (!all.isAfterLast()) {
            gl.h5 h5Var = new gl.h5();
            h5Var.convertFrom(all);
            HashMap map = new HashMap();
            String field_sessionId = h5Var.field_sessionId;
            kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
            map.put("sessionId", field_sessionId);
            map.put("unreadCount", Integer.valueOf(h5Var.field_unReadCount));
            arrayList.add(map);
            all.moveToNext();
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object obj2 = ((Map) it.next()).get("sessionId");
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            arrayList2.add((String) obj2);
        }
        LinkedList linkedList = new LinkedList(arrayList2);
        ((g20.k) ((h20.k) bv4.n0.c(h20.k.class))).getClass();
        new fw2.b(linkedList).j().H(new p5(arrayList, rVar));
    }
}
