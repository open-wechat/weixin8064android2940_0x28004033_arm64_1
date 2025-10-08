package com.tencent.mm.plugin.finder.storage;

import com.tencent.wechat.aff.finder.FinderPrefetchManager;

/* loaded from: classes2.dex */
public final class up extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final up f120517d = new up();

    public up() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_STAR_RECOMMEND_TIPS_SHOW_COUNT_INT_SYNC, 0);
        FinderPrefetchManager.getInstance().resetEduTipsRecordWithKey(gf5.ld0.emFinderNewbieGuideType_MoreSimilarContentAfterThumbLike);
        return oh5.f0.f319900a;
    }
}
