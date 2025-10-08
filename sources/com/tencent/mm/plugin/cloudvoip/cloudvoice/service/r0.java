package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import com.tencent.mm.sdk.platformtools.l5;

/* loaded from: classes8.dex */
public class r0 implements l5 {

    /* renamed from: a */
    public final /* synthetic */ i1 f90639a;

    public r0(i1 i1Var) {
        this.f90639a = i1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.l5
    public void a(int i16) {
        i1 i1Var = this.f90639a;
        if (i16 == 0) {
            i1Var.f90482b.l(new q0(this));
        } else {
            if (i16 != 2) {
                return;
            }
            i1Var.f90482b.l(new p0(this));
        }
    }
}
