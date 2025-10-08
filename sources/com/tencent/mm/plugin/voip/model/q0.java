package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class q0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f166736d;

    public q0(g1 g1Var) {
        this.f166736d = g1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f166736d.B.a(null, false, 7);
        return true;
    }
}
