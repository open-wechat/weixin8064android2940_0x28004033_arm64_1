package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final m f161543d = new m();

    public m() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observerLiveListEvent$1$1$1");
        long jLongValue = ((Number) obj).longValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observerLiveListEvent$1$1$1");
        String strT0 = pw3.x0.t0(jLongValue);
        kotlin.jvm.internal.o.f(strT0, "longToString(...)");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observerLiveListEvent$1$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observerLiveListEvent$1$1$1");
        return strT0;
    }
}
