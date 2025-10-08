package com.tencent.mm.plugin.finder.profile.uic;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class a5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f116589d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(2);
        this.f116589d = finderProfileFeedUIC;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        RecyclerView recyclerView = this.f116589d.getRlLayout().getRecyclerView();
        if (recyclerView != null) {
            recyclerView.getViewTreeObserver().addOnPreDrawListener(new z4(recyclerView, recyclerView, iIntValue, this.f116589d, iIntValue2));
        }
        return oh5.f0.f319900a;
    }
}
