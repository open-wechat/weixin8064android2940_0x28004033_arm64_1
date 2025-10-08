package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;

/* loaded from: classes2.dex */
public final class xk extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ il f117494d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk(il ilVar) {
        super(2);
        this.f117494d = ilVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        FinderProfileFeedLoader.ProfileResponse resp = (FinderProfileFeedLoader.ProfileResponse) obj2;
        kotlin.jvm.internal.o.g(resp, "resp");
        this.f117494d.f116951u = resp.getPullType();
        return oh5.f0.f319900a;
    }
}
