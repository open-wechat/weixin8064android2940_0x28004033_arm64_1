package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public class u2 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ w2 f93527d;

    public u2(w2 w2Var) {
        this.f93527d = w2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ScanDeviceLogic", "Restart scanning...", null);
        l3.fa().d(0, this.f93527d);
        return true;
    }
}
