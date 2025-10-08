package com.tencent.mm.plugin.multitalk.ui;

import com.tencent.mm.plugin.multitalk.model.j1;
import com.tencent.mm.plugin.multitalk.model.v0;

/* loaded from: classes13.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f141446d;

    public b(h hVar) {
        this.f141446d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f141446d.f141476w;
        if (aVar != null) {
            v0 v0Var = ((j1) aVar).f141217a;
            v0Var.X();
            v0Var.C(false);
        }
    }
}
