package com.tencent.mm.feature.performance.scheduler;

import com.tencent.mm.autogen.events.SchedulerTriggerEvent;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public abstract class d {
    public static final void a(String str) {
        boolean z16 = x8.f182599a;
        c4.b(true);
        SchedulerTriggerEvent schedulerTriggerEvent = new SchedulerTriggerEvent();
        schedulerTriggerEvent.f52087g.f212744a = str;
        schedulerTriggerEvent.c("MicroMsg.BgScheduler");
    }
}
