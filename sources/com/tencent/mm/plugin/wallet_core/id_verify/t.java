package com.tencent.mm.plugin.wallet_core.id_verify;

import com.tencent.mm.sdk.platformtools.x8;
import wq4.o75;

/* loaded from: classes10.dex */
public class t implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f169474a;

    public t(u uVar) {
        this.f169474a = uVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        u uVar = this.f169474a;
        if (uVar.f390010a.isFinishing() || uVar.f390010a.isDestroyed() || fVar.f66520a != 0 || fVar.f66521b != 0) {
            return null;
        }
        o75 o75Var = (o75) fVar.f66523d;
        if (o75Var.f406357d == 0 || x8.K0(o75Var.f406358e)) {
            return null;
        }
        com.tencent.mm.wallet_core.ui.r1.N(((o75) fVar.f66523d).f406358e);
        return null;
    }
}
