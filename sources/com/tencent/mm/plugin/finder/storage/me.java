package com.tencent.mm.plugin.finder.storage;

import com.tencent.wechat.aff.finder.FinderPrefetchManager;

/* loaded from: classes2.dex */
public final class me extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final me f120041d = new me();

    public me() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderPrefetchManager.getInstance().markEduTipsNeverShowWithKey(gf5.ld0.emFinderNewbieGuideType_ThumbHeartLikeEdu);
        return oh5.f0.f319900a;
    }
}
