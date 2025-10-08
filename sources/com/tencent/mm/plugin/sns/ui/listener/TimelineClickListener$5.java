package com.tencent.mm.plugin.sns.ui.listener;

import com.tencent.mm.autogen.events.TimelinePlayBackAnimEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes4.dex */
class TimelineClickListener$5 extends IListener<TimelinePlayBackAnimEvent> {

    /* renamed from: d */
    public final /* synthetic */ i f159740d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineClickListener$5(i iVar, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f159740d = iVar;
        this.__eventId = -548976483;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5");
        TimelinePlayBackAnimEvent timelinePlayBackAnimEvent = (TimelinePlayBackAnimEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5");
        m2.j("MicroMsg.TimelineClickListener", "receive timeline back anim event", null);
        i iVar = this.f159740d;
        boolean z16 = true;
        if (i.r(iVar) != null) {
            x3.h(new z0(this, timelinePlayBackAnimEvent.f52230g.f214188a));
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5");
        } else if (i.t(iVar) != null) {
            x3.h(new b1(this, timelinePlayBackAnimEvent.f52230g.f214188a));
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5");
        } else {
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5");
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$5");
        return z16;
    }
}
