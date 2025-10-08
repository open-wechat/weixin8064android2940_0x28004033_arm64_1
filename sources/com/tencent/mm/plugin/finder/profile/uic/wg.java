package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.profile.FinderProfilePaidCollectionFragment;
import java.util.List;
import wq4.dg2;

/* loaded from: classes2.dex */
public final class wg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f117449d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f117450e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dg2 f117451f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg(FinderProfileTabUIC finderProfileTabUIC, List list, dg2 dg2Var) {
        super(0);
        this.f117449d = finderProfileTabUIC;
        this.f117450e = list;
        this.f117451f = dg2Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfilePaidCollectionFragment finderProfilePaidCollectionFragment = new FinderProfilePaidCollectionFragment();
        finderProfilePaidCollectionFragment.f116366t = this.f117450e;
        finderProfilePaidCollectionFragment.f116367u = this.f117451f.getByteString(4);
        this.f117449d.w4(15, finderProfilePaidCollectionFragment);
        return oh5.f0.f319900a;
    }
}
