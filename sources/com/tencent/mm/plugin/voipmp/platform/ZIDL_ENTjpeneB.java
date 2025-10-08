package com.tencent.mm.plugin.voipmp.platform;

import com.tencent.mm.repairer.config.ilink_voip.RepairConfigVoIPMPMultiPathUsingCellularTipTime;
import com.tencent.mm.repairer.config.ilink_voip.RepairConfigVoIPMPSimulateCellularNetwork;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import v55.c1;

/* loaded from: classes10.dex */
class ZIDL_ENTjpeneB extends ZidlBaseBridge {

    /* renamed from: a, reason: collision with root package name */
    public o0 f167237a;

    public int ZIDL_A() {
        ((p85.a) this.f167237a).getClass();
        return c1.f378898a.g(new RepairConfigVoIPMPMultiPathUsingCellularTipTime());
    }

    public boolean ZIDL_B() {
        ((p85.a) this.f167237a).getClass();
        return c1.f378898a.g(new RepairConfigVoIPMPSimulateCellularNetwork()) == 1;
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        this.f167237a = (o0) obj;
    }
}
