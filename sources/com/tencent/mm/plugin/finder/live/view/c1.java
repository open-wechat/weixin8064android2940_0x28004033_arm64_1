package com.tencent.mm.plugin.finder.live.view;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAfterRecommendPanelView f109815d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(FinderLiveAfterRecommendPanelView finderLiveAfterRecommendPanelView) {
        super(0);
        this.f109815d = finderLiveAfterRecommendPanelView;
    }

    @Override // di5.a
    public Object invoke() {
        return (ViewGroup) this.f109815d.findViewById(R.id.bb4);
    }
}
