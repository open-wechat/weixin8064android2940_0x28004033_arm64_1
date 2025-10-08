package com.tencent.mm.plugin.finder.profile.uic;

import wq4.vr2;

/* loaded from: classes2.dex */
public final class s5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117314d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(2);
        this.f117314d = finderProfileFeedUIC;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        vr2 item = (vr2) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(item, "item");
        FinderProfileFeedUIC finderProfileFeedUIC = this.f117314d;
        if (zBooleanValue) {
            finderProfileFeedUIC.getFeedLoader().switchToTopic(item.getLong(1));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(21570, finderProfileFeedUIC.getUsername() + ",2," + ah0.v.t(item.getLong(1)));
        } else {
            finderProfileFeedUIC.getFeedLoader().switchToTopic(0L);
        }
        return oh5.f0.f319900a;
    }
}
