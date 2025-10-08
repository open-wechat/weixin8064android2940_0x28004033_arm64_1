package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.profile.FinderProfileCourseFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import java.util.List;
import wq4.ru0;

/* loaded from: classes2.dex */
public final class og extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f117203d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f117204e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ru0 f117205f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og(List list, FinderProfileTabUIC finderProfileTabUIC, ru0 ru0Var) {
        super(0);
        this.f117203d = list;
        this.f117204e = finderProfileTabUIC;
        this.f117205f = ru0Var;
    }

    @Override // di5.a
    public Object invoke() {
        List list = this.f117203d;
        boolean z16 = !list.isEmpty();
        FinderProfileTabUIC finderProfileTabUIC = this.f117204e;
        if (z16) {
            FinderProfileCourseFragment finderProfileCourseFragment = new FinderProfileCourseFragment();
            finderProfileCourseFragment.f116361t = list;
            finderProfileCourseFragment.f116362u = this.f117205f.getString(4);
            finderProfileTabUIC.w4(14, finderProfileCourseFragment);
        } else {
            FinderTabUIC.d4(finderProfileTabUIC, 14, 0, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
