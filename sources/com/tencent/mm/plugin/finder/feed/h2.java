package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.autogen.events.ActivityFeedRemoveEvent;

/* loaded from: classes2.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ActivityFeedRemoveEvent f101015d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l2 f101016e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(ActivityFeedRemoveEvent activityFeedRemoveEvent, l2 l2Var) {
        super(0);
        this.f101015d = activityFeedRemoveEvent;
        this.f101016e = l2Var;
    }

    @Override // di5.a
    public Object invoke() {
        dl.f fVar = this.f101015d.f51312g;
        long j16 = fVar.f212761a;
        l2 l2Var = this.f101016e;
        if (j16 != 0) {
            hi2.y.i2(l2Var.f102684e, j16, false, 2, null);
        } else {
            hi2.y.I0(l2Var.f102684e, new hi2.e(0, 0L, fVar.f212762b, 3, null), false, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
