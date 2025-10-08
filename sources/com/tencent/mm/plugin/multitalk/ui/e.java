package com.tencent.mm.plugin.multitalk.ui;

import com.tencent.mm.plugin.multitalk.model.j1;
import com.tencent.mm.plugin.multitalk.model.v0;

/* loaded from: classes13.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f141471d;

    public e(h hVar) {
        this.f141471d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f141471d.f141476w;
        if (aVar != null) {
            v0 v0Var = ((j1) aVar).f141217a;
            v0Var.X();
            v0Var.C(false);
        }
    }
}
