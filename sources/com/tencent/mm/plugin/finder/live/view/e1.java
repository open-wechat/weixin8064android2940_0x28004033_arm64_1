package com.tencent.mm.plugin.finder.live.view;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAfterRecommendPanelView f109897d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(FinderLiveAfterRecommendPanelView finderLiveAfterRecommendPanelView) {
        super(0);
        this.f109897d = finderLiveAfterRecommendPanelView;
    }

    @Override // di5.a
    public Object invoke() {
        return (ViewGroup) this.f109897d.findViewById(R.id.bcl);
    }
}
