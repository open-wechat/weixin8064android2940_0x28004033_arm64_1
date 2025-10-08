package com.tencent.mm.plugin.finder.live.view;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class k1 implements i40.u {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveAnchorDataPanelView f110060a;

    public k1(FinderLiveAnchorDataPanelView finderLiveAnchorDataPanelView) {
        this.f110060a = finderLiveAnchorDataPanelView;
    }

    @Override // i40.u
    public void onBodySizeChange(String str, long j16, long j17, float f16, float f17) throws Resources.NotFoundException {
        FinderLiveAnchorDataPanelView finderLiveAnchorDataPanelView = this.f110060a;
        int dimensionPixelOffset = finderLiveAnchorDataPanelView.getContext().getResources().getDimensionPixelOffset(R.dimen.cz);
        int iA = f17 > 0.0f ? s65.x.a(finderLiveAnchorDataPanelView.getContext(), f17) : dimensionPixelOffset;
        boolean z16 = iA > dimensionPixelOffset * 2;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorDataPanelView", "onBodySizeChange: isExpand=" + z16 + ", realHeight=" + iA + ", appId=" + str + ", width=" + f16 + ", height=" + f17 + ", appUuid=" + j16 + ", pageId=" + j17, null);
        ah0.v.V(new j1(finderLiveAnchorDataPanelView, iA, z16));
    }
}
