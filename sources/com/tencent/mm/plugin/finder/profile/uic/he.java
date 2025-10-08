package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Intent;

/* loaded from: classes2.dex */
public final class he extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f116865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f116866e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderProfileReplayLiveUIC f116867f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he(Intent intent, long j16, FinderProfileReplayLiveUIC finderProfileReplayLiveUIC) {
        super(2);
        this.f116865d = intent;
        this.f116866e = j16;
        this.f116867f = finderProfileReplayLiveUIC;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intent intent = (Intent) obj2;
        kotlin.jvm.internal.o.g(intent, "intent");
        Intent intent2 = this.f116865d;
        intent2.putExtra("CURRENT_FEED_ID", this.f116866e);
        intent2.putExtra("LAUNCH_WITH_ANIM", zBooleanValue);
        bv4.m mVarC = bv4.n0.c(dz0.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.qa.Se((dz0.qa) mVarC, this.f116867f.getActivity(), this.f116865d, false, 4, null);
        return oh5.f0.f319900a;
    }
}
