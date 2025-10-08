package com.tencent.mm.ui.bizchat;

import bu0.x2;
import com.tencent.mm.storage.q3;
import nt0.n8;

/* loaded from: classes7.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f186377d;

    public m(n nVar) {
        this.f186377d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        cu0.g gVarFa = x2.Fa();
        n nVar = this.f186377d;
        gVarFa.O0(nVar.f186378d.f186320u);
        if (x2.Fa().d1(nVar.f186378d.f186312m) <= 0) {
            ((q3) n8.b().s()).k(nVar.f186378d.f186312m);
        }
    }
}
