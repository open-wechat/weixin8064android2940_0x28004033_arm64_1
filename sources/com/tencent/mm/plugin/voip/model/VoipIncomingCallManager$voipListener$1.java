package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/voip/model/VoipIncomingCallManager$voipListener$1", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/VoipEvent;", "plugin-voip_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class VoipIncomingCallManager$voipListener$1 extends IListener<VoipEvent> {
    public VoipIncomingCallManager$voipListener$1(s1 s1Var, com.tencent.mm.app.b0 b0Var) {
        super(b0Var);
        this.__eventId = -797557590;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        VoipEvent event = (VoipEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (event.f52286g.f214525b != 11) {
            return false;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new r1(null));
        return false;
    }
}
