package com.tencent.mm.feature.avatar;

import bv4.n0;

/* loaded from: classes8.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f62067d;

    public m(String str) {
        this.f62067d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((w) ((rt.a0) n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.l0 l0Var = new com.tencent.mm.modelavatar.l0();
        l0Var.a(this.f62067d, new n(l0Var));
    }
}
