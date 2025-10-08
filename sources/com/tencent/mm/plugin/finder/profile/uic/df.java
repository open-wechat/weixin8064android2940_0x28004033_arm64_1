package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileShopLoader;

/* loaded from: classes2.dex */
public final class df extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ rf f116703d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df(rf rfVar) {
        super(0);
        this.f116703d = rfVar;
    }

    @Override // di5.a
    public Object invoke() {
        rf rfVar = this.f116703d;
        long fromFeedId = rfVar.getFromFeedId();
        int iIntValue = ((Number) ((oh5.n) rfVar.f117289n).getValue()).intValue();
        String username = rfVar.getUsername();
        kotlin.jvm.internal.o.d(username);
        String stringExtra = rfVar.getIntent().getStringExtra("key_ec_source");
        if (stringExtra == null) {
            stringExtra = "";
        }
        return new FinderProfileShopLoader(fromFeedId, iIntValue, username, stringExtra, rfVar.getContextObj());
    }
}
