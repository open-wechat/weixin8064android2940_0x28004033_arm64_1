package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileTingAudioListLoader;

/* loaded from: classes2.dex */
public final class qi extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileTingAudioUIC f117263d;

    /* renamed from: e */
    public final /* synthetic */ FinderProfileTingAudioListLoader f117264e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi(FinderProfileTingAudioUIC finderProfileTingAudioUIC, FinderProfileTingAudioListLoader finderProfileTingAudioListLoader) {
        super(3);
        this.f117263d = finderProfileTingAudioUIC;
        this.f117264e = finderProfileTingAudioListLoader;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (!zBooleanValue2) {
            this.f117263d.getRlLayout().h();
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f117264e.getF116508d(), "fetchCallback isInit:" + zBooleanValue + " hasMore:" + zBooleanValue2, null);
        return oh5.f0.f319900a;
    }
}
