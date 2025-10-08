package com.tencent.mm.plugin.voip_cs.model;

import com.tencent.mm.sdk.platformtools.d4;
import rg0.j1;

/* loaded from: classes13.dex */
public class k implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f167199d;

    public k(l lVar) {
        this.f167199d = lVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        l lVar = this.f167199d;
        lVar.getClass();
        j1.d().a(com.tencent.mm.plugin.appbrand.jsapi.share.g.CTRL_INDEX, lVar);
        j1.d().g(new ae4.b(g.da().f444390a.f166835r, g.da().f444390a.f166841t));
        return true;
    }
}
