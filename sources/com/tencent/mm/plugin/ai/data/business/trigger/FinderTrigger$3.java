package com.tencent.mm.plugin.ai.data.business.trigger;

import androidx.lifecycle.y;
import com.tencent.mm.autogen.events.KvReportEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.ki;
import rd5.t0;

/* loaded from: classes9.dex */
class FinderTrigger$3 extends IListener<KvReportEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f70290d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderTrigger$3(g gVar, y yVar) {
        super(yVar);
        this.f70290d = gVar;
        this.__eventId = -624982229;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        ki kiVar;
        KvReportEvent kvReportEvent = (KvReportEvent) iEvent;
        if (kvReportEvent == null || (kiVar = kvReportEvent.f51807g) == null || kiVar.f213418a != 19943) {
            return false;
        }
        ((t0) t0.f344539d).h(new f(this, kvReportEvent), "Ai_thread");
        return false;
    }
}
