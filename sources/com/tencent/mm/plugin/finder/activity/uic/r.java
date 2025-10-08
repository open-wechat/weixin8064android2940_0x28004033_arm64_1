package com.tencent.mm.plugin.finder.activity.uic;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderActivityParticipateUIC f96453d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(FinderActivityParticipateUIC finderActivityParticipateUIC) {
        super(0);
        this.f96453d = finderActivityParticipateUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderActivityParticipateUIC finderActivityParticipateUIC = this.f96453d;
        int i16 = finderActivityParticipateUIC.f96332r;
        if (i16 > 0) {
            int i17 = i16 - 1;
            finderActivityParticipateUIC.f96332r = i17;
            finderActivityParticipateUIC.Q3(i17);
            m2.j("FinderActivityParticipateUIC", "activityParticipateCount minus: " + finderActivityParticipateUIC.f96332r, null);
        }
        return oh5.f0.f319900a;
    }
}
