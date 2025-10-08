package com.tencent.mm.feature.performance.scheduler;

import java.util.LinkedList;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final g f63741d = new g();

    public g() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z trigger = (z) obj;
        kotlin.jvm.internal.o.g(trigger, "$this$trigger");
        long millis = TimeUnit.MINUTES.toMillis(7L);
        LinkedList linkedList = trigger.f63782b;
        linkedList.addFirst(new r(millis));
        linkedList.addFirst(new y(true, TimeUnit.SECONDS.toMillis(30L)));
        return oh5.f0.f319900a;
    }
}
