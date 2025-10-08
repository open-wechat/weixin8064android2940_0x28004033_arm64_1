package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;

/* loaded from: classes2.dex */
public final class m4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117116d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(0);
        this.f117116d = finderProfileFeedUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileFeedUIC finderProfileFeedUIC = this.f117116d;
        FinderRefreshLayout rlLayout = finderProfileFeedUIC.getRlLayout();
        kotlin.jvm.internal.o.f(rlLayout, "access$getRlLayout(...)");
        return new l4(finderProfileFeedUIC, rlLayout);
    }
}
