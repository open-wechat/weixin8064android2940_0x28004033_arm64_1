package com.tencent.mm.plugin.game;

import com.tencent.mm.autogen.events.GameMessageStorageNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes9.dex */
public class j0 extends wo4.a {
    public j0(n0 n0Var) {
    }

    @Override // wo4.a
    public IEvent a(String str) {
        GameMessageStorageNotifyEvent gameMessageStorageNotifyEvent = new GameMessageStorageNotifyEvent();
        gameMessageStorageNotifyEvent.f51711g.getClass();
        return gameMessageStorageNotifyEvent;
    }

    @Override // wo4.a
    public ht4.q0 b() {
        return ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga();
    }
}
