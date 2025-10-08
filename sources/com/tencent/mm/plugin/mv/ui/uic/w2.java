package com.tencent.mm.plugin.mv.ui.uic;

import nt0.kc;

/* loaded from: classes9.dex */
public final class w2 implements u64.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ xa3.u f142696a;

    public w2(xa3.u uVar) {
        this.f142696a = uVar;
    }

    @Override // u64.u
    public void onPause() {
        xa3.u uVar = this.f142696a;
        if (uVar.f421985v > 0) {
            uVar.f421986w += kc.c() - uVar.f421985v;
            uVar.f421985v = 0L;
        }
    }

    @Override // u64.u
    public void onResume() {
        xa3.u uVar = this.f142696a;
        if (uVar.f421985v > 0) {
            uVar.f421986w += kc.c() - uVar.f421985v;
        }
        uVar.f421985v = kc.c();
    }
}
