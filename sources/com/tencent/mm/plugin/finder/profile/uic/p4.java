package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class p4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117219d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(0);
        this.f117219d = finderProfileFeedUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileFeedUIC finderProfileFeedUIC = this.f117219d;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("", "page_pull_up_refresh", fk2.x1.f230685a.b(finderProfileFeedUIC.getContextObj(), ph5.c1.j(new oh5.l("source_feedid", ah0.v.t(finderProfileFeedUIC.getFromFeedId())), new oh5.l("author_finder_username", finderProfileFeedUIC.getUsername()))), 1, false);
        return oh5.f0.f319900a;
    }
}
