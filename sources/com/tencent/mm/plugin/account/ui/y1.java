package com.tencent.mm.plugin.account.ui;

import com.tencent.mm.plugin.account.gatewayreg.GetMobileRespData;

/* loaded from: classes4.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ GateWayMobileUI f69965d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(GateWayMobileUI gateWayMobileUI) {
        super(0);
        this.f69965d = gateWayMobileUI;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        GetMobileRespData getMobileRespData = (GetMobileRespData) ((oh5.n) this.f69965d.f69033e).getValue();
        return (getMobileRespData == null || (str = getMobileRespData.f68954f) == null) ? "" : str;
    }
}
