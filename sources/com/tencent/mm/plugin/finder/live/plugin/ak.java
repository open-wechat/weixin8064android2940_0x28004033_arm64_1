package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class ak extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z52.h f105985d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak(z52.h hVar) {
        super(0);
        this.f105985d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        y62.ti tiVar;
        LiveRoomControllerStore liveRoomControllerStore = qb2.nc.F;
        if (liveRoomControllerStore != null && (tiVar = (y62.ti) liveRoomControllerStore.controller(y62.ti.class)) != null) {
            tiVar.T3(this.f105985d);
        }
        return oh5.f0.f319900a;
    }
}
