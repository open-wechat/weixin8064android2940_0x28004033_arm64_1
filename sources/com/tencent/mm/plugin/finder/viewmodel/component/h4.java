package com.tencent.mm.plugin.finder.viewmodel.component;

import android.widget.ProgressBar;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class h4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAtFeedManageUIC f126518d;

    /* renamed from: e */
    public final /* synthetic */ i4 f126519e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(FinderAtFeedManageUIC finderAtFeedManageUIC, i4 i4Var) {
        super(0);
        this.f126518d = finderAtFeedManageUIC;
        this.f126519e = i4Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderAtFeedManageUIC finderAtFeedManageUIC = this.f126518d;
        try {
            if (!finderAtFeedManageUIC.getActivity().isFinishing()) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.AtFeedManageUIC", "[updateState] state=" + finderAtFeedManageUIC.D3().f113906i + " cachedState=" + finderAtFeedManageUIC.D3().f113907m, null);
                FinderAtFeedManageUIC.B3(finderAtFeedManageUIC).setOnClickListener(null);
                FinderAtFeedManageUIC.B3(finderAtFeedManageUIC).setVisibility(8);
                TextView tipsNoContent = FinderAtFeedManageUIC.C3(finderAtFeedManageUIC).f429115e;
                kotlin.jvm.internal.o.f(tipsNoContent, "tipsNoContent");
                TextView tipsRetry = FinderAtFeedManageUIC.C3(finderAtFeedManageUIC).f429116f;
                kotlin.jvm.internal.o.f(tipsRetry, "tipsRetry");
                ProgressBar tipsLoading = FinderAtFeedManageUIC.C3(finderAtFeedManageUIC).f429114d;
                kotlin.jvm.internal.o.f(tipsLoading, "tipsLoading");
                if (finderAtFeedManageUIC.D3().f113907m == oe2.n.f319008e || finderAtFeedManageUIC.D3().f113907m == oe2.n.f319010g) {
                    finderAtFeedManageUIC.F3().setSuperNestedScroll(false);
                    int iOrdinal = finderAtFeedManageUIC.D3().f113906i.ordinal();
                    if (iOrdinal == 1) {
                        FinderAtFeedManageUIC.B3(finderAtFeedManageUIC).setVisibility(0);
                        tipsNoContent.setVisibility(8);
                        tipsRetry.setVisibility(8);
                        tipsLoading.setVisibility(0);
                    } else if (iOrdinal == 2) {
                        FinderAtFeedManageUIC.B3(finderAtFeedManageUIC).setVisibility(0);
                        tipsNoContent.setVisibility(0);
                        tipsRetry.setVisibility(8);
                        tipsLoading.setVisibility(8);
                    } else if (iOrdinal == 3) {
                        FinderAtFeedManageUIC.B3(finderAtFeedManageUIC).setVisibility(0);
                        tipsNoContent.setVisibility(8);
                        tipsRetry.setVisibility(0);
                        tipsLoading.setVisibility(8);
                        FinderAtFeedManageUIC.B3(finderAtFeedManageUIC).setOnClickListener(new g4(finderAtFeedManageUIC, this.f126519e));
                    }
                } else {
                    finderAtFeedManageUIC.F3().setSuperNestedScroll(false);
                }
            }
        } catch (NullPointerException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.AtFeedManageUIC", e16, "", new Object[0]);
        }
        return oh5.f0.f319900a;
    }
}
