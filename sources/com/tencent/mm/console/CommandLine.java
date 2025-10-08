package com.tencent.mm.console;

import com.tencent.mm.autogen.events.CommandProcessorEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes7.dex */
public class CommandLine extends IListener<CommandProcessorEvent> {
    public CommandLine() {
        super(com.tencent.mm.app.b0.f50648d);
        this.__eventId = 1064607011;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        CommandProcessorEvent commandProcessorEvent = (CommandProcessorEvent) iEvent;
        dl.l3 l3Var = commandProcessorEvent.f51419h;
        dl.k3 k3Var = commandProcessorEvent.f51418g;
        l3Var.f213482a = j0.e(k3Var.f213381b, k3Var.f213380a, k3Var.f213382c);
        return false;
    }
}
