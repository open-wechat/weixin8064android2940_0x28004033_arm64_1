package com.tencent.mm.plugin.finder.live.view;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class ga implements i40.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveProductSizeAssistPanelView f109973a;

    public ga(FinderLiveProductSizeAssistPanelView finderLiveProductSizeAssistPanelView) {
        this.f109973a = finderLiveProductSizeAssistPanelView;
    }

    @Override // i40.u
    public void onBodySizeChange(String str, long j16, long j17, float f16, float f17) throws Resources.NotFoundException {
        FinderLiveProductSizeAssistPanelView finderLiveProductSizeAssistPanelView = this.f109973a;
        int dimensionPixelOffset = finderLiveProductSizeAssistPanelView.getContext().getResources().getDimensionPixelOffset(R.dimen.f36518cz);
        int iA = f17 > 0.0f ? s65.x.a(finderLiveProductSizeAssistPanelView.getContext(), f17) : dimensionPixelOffset;
        boolean z16 = iA > dimensionPixelOffset * 2;
        int iA2 = f16 > 0.0f ? s65.x.a(finderLiveProductSizeAssistPanelView.getContext(), f16) : finderLiveProductSizeAssistPanelView.getContext().getResources().getDimensionPixelOffset(R.dimen.f36481c1);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveProductSizeAssistPanelView", "onBodySizeChange: isExpand=" + z16 + ", realHeight=" + iA + ", appId=" + str + ", width=" + f16 + ", height=" + f17 + ", appUuid=" + j16 + ", pageId=" + j17, null);
        finderLiveProductSizeAssistPanelView.f109714g = iA;
        if (finderLiveProductSizeAssistPanelView.getLayoutParams().height > iA) {
            return;
        }
        ah0.v.V(new fa(finderLiveProductSizeAssistPanelView, iA, iA2));
    }
}
