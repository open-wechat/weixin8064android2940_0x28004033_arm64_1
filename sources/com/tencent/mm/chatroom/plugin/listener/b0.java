package com.tencent.mm.chatroom.plugin.listener;

import com.tencent.mm.autogen.events.NotifyGroupTodoEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.p3;
import dl.ql;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class b0 extends com.tencent.mm.sdk.event.n {
    public b0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ql qlVar;
        int i16;
        NotifyGroupTodoEvent notifyGroupTodoEvent = (NotifyGroupTodoEvent) iEvent;
        if (notifyGroupTodoEvent != null && (i16 = (qlVar = notifyGroupTodoEvent.f51891g).f213924a) == 0) {
            m2.j("MicroMsg.NotifyGroupTodoEventIListener", "NotifyGroupTodoEvent %s", qlVar.f213925b, qlVar.f213926c, Integer.valueOf(i16));
            if (d3.A4(qlVar.f213925b)) {
                p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p(qlVar.f213925b);
                if (p3VarP == null) {
                    p3VarP = new p3(qlVar.f213925b);
                    p3VarP.u1(System.currentTimeMillis());
                    ((u1) ((i3) j1.s(i3.class))).ga().I(p3VarP);
                }
                p3VarP.K1(1);
                p3VarP.H1(s53.a.b(p3VarP, 1, System.currentTimeMillis()));
                ((u1) ((i3) j1.s(i3.class))).ga().a0(p3VarP, p3VarP.l1(), false, true);
            }
        }
        return false;
    }
}
