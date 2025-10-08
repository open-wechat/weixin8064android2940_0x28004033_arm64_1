package com.tencent.mm.plugin.finder.live.view;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAfterRecommendPanelView f109983d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(FinderLiveAfterRecommendPanelView finderLiveAfterRecommendPanelView) {
        super(0);
        this.f109983d = finderLiveAfterRecommendPanelView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f109983d.findViewById(R.id.loa);
    }
}
