package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;
import wq4.na2;
import wq4.ns0;

/* loaded from: classes.dex */
public final class j0 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAggregationSettingUI f121708d;

    public j0(FinderAggregationSettingUI finderAggregationSettingUI) {
        this.f121708d = finderAggregationSettingUI;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        na2 req = (na2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        if (req.getInteger(0) == 4) {
            FinderAggregationSettingUI finderAggregationSettingUI = this.f121708d;
            finderAggregationSettingUI.setResult(-1);
            tw4.u7.h(finderAggregationSettingUI.getContext(), finderAggregationSettingUI.getContext().getResources().getString(R.string.f47920ns2));
        }
    }
}
