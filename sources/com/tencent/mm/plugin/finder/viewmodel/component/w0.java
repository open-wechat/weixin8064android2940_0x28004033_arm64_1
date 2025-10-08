package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public final class w0 {
    public w0(kotlin.jvm.internal.i iVar) {
    }

    public static y0 a(w0 w0Var, int i16, int i17, Object obj) {
        int i18;
        if ((i17 & 1) != 0) {
            com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
            i16 = ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.Pc).getValue()).p()).intValue();
        }
        w0Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        oh5.g gVar = b1.f125801n;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((oh5.n) b1.f125801n).getValue();
        if ((copyOnWriteArrayList instanceof Collection) && copyOnWriteArrayList.isEmpty()) {
            i18 = 0;
        } else {
            Iterator it = copyOnWriteArrayList.iterator();
            i18 = 0;
            while (it.hasNext()) {
                Long updateTimeMs = ((ad0.f) it.next()).f2489b;
                kotlin.jvm.internal.o.f(updateTimeMs, "updateTimeMs");
                if ((updateTimeMs.longValue() >= timeInMillis) && (i18 = i18 + 1) < 0) {
                    ph5.c0.o();
                    throw null;
                }
            }
        }
        return new y0(i18 >= i16 && i16 != -1, i18);
    }
}
