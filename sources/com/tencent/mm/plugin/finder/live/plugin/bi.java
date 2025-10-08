package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class bi extends zh {
    public final ViewGroup C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(ViewGroup entranceRoot, aj0.c statusMonitor) {
        super(entranceRoot, statusMonitor);
        kotlin.jvm.internal.o.g(entranceRoot, "entranceRoot");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.C = entranceRoot;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.zh, com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
        ((kotlinx.coroutines.flow.p2) ((h62.n) P0(h62.n.class)).f259285h).e(Boolean.valueOf(i16 == 0));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.zh
    public String t1() {
        return "game_player_frame_set_container";
    }
}
