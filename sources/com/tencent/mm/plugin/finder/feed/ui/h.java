package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAccountRecommendListUI f104345d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(FinderAccountRecommendListUI finderAccountRecommendListUI) {
        super(0);
        this.f104345d = finderAccountRecommendListUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f104345d.getIntent().getStringExtra("profile_username");
        return stringExtra == null ? "" : stringExtra;
    }
}
