package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Intent;

/* loaded from: classes2.dex */
public final class ie extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f116923d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f116924e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderProfileReplayLiveUIC f116925f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie(Intent intent, long j16, FinderProfileReplayLiveUIC finderProfileReplayLiveUIC) {
        super(0);
        this.f116923d = intent;
        this.f116924e = j16;
        this.f116925f = finderProfileReplayLiveUIC;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = this.f116923d;
        intent.putExtra("CURRENT_FEED_ID", this.f116924e);
        intent.putExtra("LAUNCH_WITH_ANIM", true);
        bv4.m mVarC = bv4.n0.c(dz0.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.qa.Se((dz0.qa) mVarC, this.f116925f.getActivity(), this.f116923d, false, 4, null);
        return oh5.f0.f319900a;
    }
}
