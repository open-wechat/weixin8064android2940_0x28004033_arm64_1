package com.tencent.mm.plugin.game;

import com.tencent.mm.autogen.events.GameLifeStorageNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes9.dex */
public class k0 extends wo4.a {
    public k0(n0 n0Var) {
    }

    @Override // wo4.a
    public IEvent a(String str) {
        GameLifeStorageNotifyEvent gameLifeStorageNotifyEvent = new GameLifeStorageNotifyEvent();
        gameLifeStorageNotifyEvent.f51709g.getClass();
        return gameLifeStorageNotifyEvent;
    }

    @Override // wo4.a
    public ht4.q0 b() {
        return ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).ga();
    }
}
