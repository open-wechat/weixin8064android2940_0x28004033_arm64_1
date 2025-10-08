package com.tencent.mm.plugin.webview.webcompt;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes6.dex */
public final class s1 {

    /* renamed from: a */
    public final ConcurrentLinkedDeque f177722a = new ConcurrentLinkedDeque();

    public final void a(b key) {
        kotlin.jvm.internal.o.g(key, "key");
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        int i16 = key.f177574d;
        g0Var.idkeyStat(1147L, i16, 1L, false);
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f177722a;
        ArrayList<Long> arrayList = new ArrayList();
        for (Object obj : concurrentLinkedDeque) {
            Long l16 = (Long) obj;
            kotlin.jvm.internal.o.d(l16);
            if (l16.longValue() > 0) {
                arrayList.add(obj);
            }
        }
        for (Long l17 : arrayList) {
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            kotlin.jvm.internal.o.d(l17);
            g0Var2.idkeyStat(l17.longValue(), i16, 1L, false);
        }
    }
}
