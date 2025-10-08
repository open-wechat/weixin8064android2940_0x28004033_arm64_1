package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final h0 f161523d = new h0();

    public h0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource$buildDBCacheResponse$idStr$1");
        pz3.a it = (pz3.a) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource$buildDBCacheResponse$idStr$1");
        kotlin.jvm.internal.o.g(it, "it");
        String strT0 = pw3.x0.t0(it.k().G0());
        kotlin.jvm.internal.o.f(strT0, "longToString(...)");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource$buildDBCacheResponse$idStr$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource$buildDBCacheResponse$idStr$1");
        return strT0;
    }
}
