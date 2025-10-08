package com.tencent.mm.plugin.finder.live.view;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveAfterRecommendPanelView f109962d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(FinderLiveAfterRecommendPanelView finderLiveAfterRecommendPanelView) {
        super(0);
        this.f109962d = finderLiveAfterRecommendPanelView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f109962d.findViewById(R.id.hph);
    }
}
