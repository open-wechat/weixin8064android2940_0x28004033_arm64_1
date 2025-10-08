package com.tencent.mm.modelbase;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class e3 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ f3 f66519d;

    public e3(f3 f3Var) {
        this.f66519d = f3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        f3 f3Var = this.f66519d;
        Boolean boolValueOf = Boolean.valueOf(f3Var.f66532e.isCanceled());
        Integer numValueOf = Integer.valueOf(f3Var.f66532e.hashCode());
        Integer numValueOf2 = Integer.valueOf(f3Var.f66537m.f66623d);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RunCgi", "Warning: Never should go here. usr canceled:%b Or NetsceneQueue Not call onGYNetEnd! %d func:%d time:%d", boolValueOf, numValueOf, numValueOf2, Long.valueOf(System.currentTimeMillis() - f3Var.f66533f));
        if (f3Var.f66532e.isCanceled() || f3Var.f66534g == 1) {
            return false;
        }
        f3Var.f66534g = 2;
        c3.a(f3Var.f66538n, f3Var.f66539o, 3, -1, "", f3Var.f66537m, f3Var.f66532e);
        return false;
    }

    public String toString() {
        return super.toString() + "|protectNotCallback";
    }
}
