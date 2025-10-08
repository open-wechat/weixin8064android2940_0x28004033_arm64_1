package com.tencent.mm.plugin.finder.live.view;

import android.graphics.drawable.ColorDrawable;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveAnchorDataPanelView f110036d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f110037e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f110038f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(FinderLiveAnchorDataPanelView finderLiveAnchorDataPanelView, int i16, boolean z16) {
        super(0);
        this.f110036d = finderLiveAnchorDataPanelView;
        this.f110037e = i16;
        this.f110038f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveAnchorDataPanelView finderLiveAnchorDataPanelView = this.f110036d;
        di5.p onExpandListener = finderLiveAnchorDataPanelView.getOnExpandListener();
        int i16 = this.f110037e;
        boolean z16 = this.f110038f;
        if (onExpandListener != null) {
            onExpandListener.invoke(Integer.valueOf(i16), Boolean.valueOf(z16));
        }
        int i17 = finderLiveAnchorDataPanelView.getLayoutParams().height;
        if (i17 != i16) {
            finderLiveAnchorDataPanelView.animate().cancel();
            if (z16) {
                finderLiveAnchorDataPanelView.animate().setUpdateListener(new i1(i16 - i17, finderLiveAnchorDataPanelView, i17)).setDuration(100L).start();
            } else {
                finderLiveAnchorDataPanelView.getLayoutParams().height = i16;
                finderLiveAnchorDataPanelView.requestLayout();
            }
        }
        finderLiveAnchorDataPanelView.setRadius(finderLiveAnchorDataPanelView.getContext().getResources().getDimension(z16 ? R.dimen.f36550dv : R.dimen.f36490c9));
        finderLiveAnchorDataPanelView.setBackground(z16 ? new ColorDrawable(finderLiveAnchorDataPanelView.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_7)) : null);
        return oh5.f0.f319900a;
    }
}
