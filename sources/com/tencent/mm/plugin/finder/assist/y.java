package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.live.api.LiveConfig;

/* loaded from: classes3.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qb2.k4 f97188d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f97189e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(qb2.k4 k4Var, boolean z16) {
        super(0);
        this.f97188d = k4Var;
        this.f97189e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        LiveConfig liveConfigD = this.f97188d.d();
        if (liveConfigD != null && this.f97189e) {
            com.tencent.mm.sdk.platformtools.x8.K0(liveConfigD.f64548p);
        }
        return oh5.f0.f319900a;
    }
}
