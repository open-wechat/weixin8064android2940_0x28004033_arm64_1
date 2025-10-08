package com.tencent.mm.plugin.base.stub;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes9.dex */
public class n0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f88356d;

    public n0(o0 o0Var) {
        this.f88356d = o0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        if (!j1.i().f345513a.f345603d) {
            return true;
        }
        synchronized (this.f88356d.f88360a) {
            m2.j("MicroMsg.WXCommProvider", "The lock was released.", null);
            this.f88356d.f88361b = true;
            this.f88356d.f88360a.notifyAll();
        }
        return false;
    }
}
