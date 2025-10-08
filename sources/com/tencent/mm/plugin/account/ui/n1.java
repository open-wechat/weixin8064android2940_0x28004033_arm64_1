package com.tencent.mm.plugin.account.ui;

import com.tencent.mm.plugin.account.gatewayreg.GetMobileRespData;
import wq4.gc4;

/* loaded from: classes4.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ GateWayMobileUI f69709d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(GateWayMobileUI gateWayMobileUI) {
        super(0);
        this.f69709d = gateWayMobileUI;
    }

    @Override // di5.a
    public Object invoke() {
        gc4 gc4Var;
        GetMobileRespData getMobileRespData = (GetMobileRespData) ((oh5.n) this.f69709d.f69033e).getValue();
        String str = (getMobileRespData == null || (gc4Var = getMobileRespData.f68953e) == null) ? null : gc4Var.f399793e;
        return str == null ? "" : str;
    }
}
