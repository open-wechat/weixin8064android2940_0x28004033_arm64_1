package com.tencent.mm.feature.performance.scheduler;

import java.util.LinkedList;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final i f63746d = new i();

    public i() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z trigger = (z) obj;
        kotlin.jvm.internal.o.g(trigger, "$this$trigger");
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long millis = timeUnit.toMillis(90L);
        LinkedList linkedList = trigger.f63782b;
        linkedList.addFirst(new r(millis));
        linkedList.addFirst(new y(true, timeUnit.toMillis(30L)));
        return oh5.f0.f319900a;
    }
}
