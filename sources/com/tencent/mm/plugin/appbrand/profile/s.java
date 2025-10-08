package com.tencent.mm.plugin.appbrand.profile;

import com.tencent.mm.plugin.appbrand.jsruntime.f0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes8.dex */
public final class s implements d4 {

    /* renamed from: d */
    public final /* synthetic */ v f82609d;

    public s(v vVar) {
        this.f82609d = vVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e;
        v vVar = this.f82609d;
        t8 t8Var = vVar.f82600e;
        f0 f0Var = (t8Var == null || (f139120e = t8Var.getF139120e()) == null) ? null : (f0) f139120e.r0(f0.class);
        if (f0Var == null) {
            return true;
        }
        f0Var.post(new r(vVar));
        return true;
    }
}
