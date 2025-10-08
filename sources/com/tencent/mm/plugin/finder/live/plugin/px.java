package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.plugin.finder.live.util.CommonCircleIndicator;

/* loaded from: classes3.dex */
public final class px implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ tx f107903d;

    public px(tx txVar) {
        this.f107903d = txVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Integer num = (Integer) obj;
        tx txVar = this.f107903d;
        CommonCircleIndicator commonCircleIndicator = txVar.f108470p;
        kotlin.jvm.internal.o.d(num);
        int iIntValue = num.intValue();
        if (commonCircleIndicator.f109370d != iIntValue) {
            commonCircleIndicator.f109370d = iIntValue;
            commonCircleIndicator.requestLayout();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MultiStreamIndicatorPlugin", "multiChannelParamsList " + txVar.f108471q + " size: " + num, null);
        if (num.intValue() <= 1 || !txVar.f108471q) {
            txVar.K0(8);
        } else {
            txVar.K0(0);
        }
    }
}
