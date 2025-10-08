package com.tencent.mm.plugin.report.service;

import com.tencent.mm.modelbase.n1;
import rg0.j1;

/* loaded from: classes3.dex */
public class l0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f148955d;

    public l0(g0 g0Var, Runnable runnable) {
        this.f148955d = runnable;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0) {
            return;
        }
        j1.e().k(this.f148955d, 5000L);
    }
}
