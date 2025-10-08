package com.tencent.mm.plugin.account.ui;

import com.tencent.mm.plugin.account.gatewayreg.GetMobileRespData;

/* loaded from: classes4.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ GateWayMobileUI f69727d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(GateWayMobileUI gateWayMobileUI) {
        super(0);
        this.f69727d = gateWayMobileUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (GetMobileRespData) this.f69727d.getIntent().getParcelableExtra("IntentKey_MobileInfo");
    }
}
