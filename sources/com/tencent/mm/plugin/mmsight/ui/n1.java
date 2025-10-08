package com.tencent.mm.plugin.mmsight.ui;

import com.tencent.mm.sdk.platformtools.x3;
import vj.m6;

/* loaded from: classes13.dex */
public class n1 implements m6 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f140575d;

    public n1(a2 a2Var) {
        this.f140575d = a2Var;
    }

    @Override // vj.m6
    public void g5() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightVideoEditor", "photoEditor onExit", null);
        a2 a2Var = this.f140575d;
        a2Var.e();
        if (a2Var.f140483p != null) {
            x3.h(new a1(this));
        }
    }

    @Override // vj.m6
    public void onFinish() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightVideoEditor", "photoEditor onFinish", null);
        this.f140575d.f140478k.g(new z0(this), true);
    }
}
