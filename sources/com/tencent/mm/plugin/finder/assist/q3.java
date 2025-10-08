package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.plugin.lite.LiteAppCenter;

/* loaded from: classes2.dex */
public final class q3 {

    /* renamed from: a, reason: collision with root package name */
    public com.tencent.mm.plugin.lite.s f97010a;

    /* renamed from: b, reason: collision with root package name */
    public p3 f97011b;

    public final synchronized boolean a() {
        if (this.f97010a == null) {
            com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
            this.f97010a = sVar;
            p3 p3Var = new p3(this);
            this.f97011b = p3Var;
            sVar.f135536d = p3Var;
            i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
            com.tencent.mm.plugin.lite.s sVar2 = this.f97010a;
            ((com.tencent.mm.feature.lite.i) g0Var).getClass();
            LiteAppCenter.addGlobalStore("wxalitenativee9ae700868f3002f12e96c843ed0a608", sVar2);
        }
        return true;
    }
}
