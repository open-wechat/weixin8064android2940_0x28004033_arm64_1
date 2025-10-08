package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class sp extends WxRecyclerAdapter {
    public final /* synthetic */ FinderImmersiveVideoUIC H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp(FinderImmersiveVideoUIC finderImmersiveVideoUIC, FinderImmersiveVideoUIC$onCreate$adapter$2 finderImmersiveVideoUIC$onCreate$adapter$2, DataBuffer dataBuffer) {
        super(finderImmersiveVideoUIC$onCreate$adapter$2, dataBuffer, false, 4, null);
        this.H = finderImmersiveVideoUIC;
    }

    @Override // c75.n0
    public androidx.recyclerview.widget.h3 U(long j16, boolean z16) {
        c75.s0 s0Var = this.H.f125587q;
        if (s0Var != null) {
            return s0Var;
        }
        kotlin.jvm.internal.o.o("holder");
        throw null;
    }
}
