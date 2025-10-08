package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileTingSongListLoader;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;

/* loaded from: classes2.dex */
public final class rj extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ yj f117301d;

    /* renamed from: e */
    public final /* synthetic */ FinderProfileTingSongListLoader f117302e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj(yj yjVar, FinderProfileTingSongListLoader finderProfileTingSongListLoader) {
        super(3);
        this.f117301d = yjVar;
        this.f117302e = finderProfileTingSongListLoader;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (!zBooleanValue2) {
            ((FinderRefreshLayout) ((oh5.n) this.f117301d.f117531m).getValue()).h();
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f117302e.getF116508d(), "fetchCallback isInit:" + zBooleanValue + " hasMore:" + zBooleanValue2, null);
        return oh5.f0.f319900a;
    }
}
