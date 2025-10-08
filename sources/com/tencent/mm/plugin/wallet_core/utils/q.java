package com.tencent.mm.plugin.wallet_core.utils;

import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class q {
    public final void a(List messages, o eventType) {
        kotlin.jvm.internal.o.g(messages, "messages");
        kotlin.jvm.internal.o.g(eventType, "eventType");
        ArrayList arrayList = new ArrayList();
        Iterator it = messages.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            i8 i8Var = (i8) next;
            if ((!i8Var.n2() || i8Var.j() == null || i8Var.V0() == null) ? false : true) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            ((rd5.t0) rd5.t0.f344539d).h(new p(arrayList, this, eventType), "MessageReportor-report");
        }
    }
}
