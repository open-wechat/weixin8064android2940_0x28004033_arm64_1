package com.tencent.mm.plugin.sns.ui.listener;

import com.tencent.mm.autogen.events.TimelinePlayClickAnimEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes4.dex */
class TimelineClickListener$4 extends IListener<TimelinePlayClickAnimEvent> {

    /* renamed from: d */
    public final /* synthetic */ i f159739d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineClickListener$4(i iVar, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f159739d = iVar;
        this.__eventId = 730732294;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$4");
        TimelinePlayClickAnimEvent timelinePlayClickAnimEvent = (TimelinePlayClickAnimEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$4");
        m2.j("MicroMsg.TimelineClickListener", "receive timeline play click anim event", null);
        i iVar = this.f159739d;
        boolean z16 = true;
        if (i.p(iVar) != null) {
            x3.h(new t0(this, timelinePlayClickAnimEvent.f52231g.f214303a));
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$4");
        } else if (i.q(iVar) != null) {
            x3.h(new v0(this, timelinePlayClickAnimEvent.f52231g.f214303a));
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$4");
        } else {
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$4");
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$4");
        return z16;
    }
}
