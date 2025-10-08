package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class tq extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final tq f120465d = new tq();

    public tq() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(30, "\u9752\u5c11\u5e74-\u6bcf\u9694\u51e0\u5206\u949f\u63d0\u9192\u4f11\u606f", null);
        o32.g.d(aVar, iw1.c0.clicfg_finder_teenager_rest_period_in_minutes, false, 2, null);
        List listQ0 = ph5.n0.Q0(new ji5.k(0, 1440));
        ji5.k kVar = new ji5.k(0, 1440);
        ArrayList arrayList = new ArrayList(ph5.d0.q(kVar, 10));
        Iterator it = kVar.iterator();
        while (((ji5.j) it).hasNext()) {
            arrayList.add(String.valueOf(((ph5.x0) it).b()));
        }
        aVar.a("FINDER_TEENAGER_REST_PERIOD_IN_MINUTES", listQ0, arrayList);
        return aVar;
    }
}
