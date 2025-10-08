package com.tencent.mm.plugin.record.ui.viewWrappers;

import com.tencent.mm.sdk.platformtools.m2;
import i40.d0;
import i40.f0;

/* loaded from: classes7.dex */
public class q implements f0 {

    /* renamed from: a */
    public final /* synthetic */ d0 f146352a;

    public q(n nVar, d0 d0Var) {
        this.f146352a = d0Var;
    }

    @Override // i40.f0
    public void fail() {
        m2.j("MicroMsg.OtherViewWrapper", "openLiteApp fail %s.", this.f146352a.f266620a);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.OtherViewWrapper", "openLiteApp success %s.", this.f146352a.f266620a);
    }
}
