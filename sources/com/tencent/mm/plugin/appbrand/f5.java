package com.tencent.mm.plugin.appbrand;

import android.view.KeyEvent;

/* loaded from: classes8.dex */
public class f5 extends ec {

    /* renamed from: c */
    public final /* synthetic */ j5 f73621c;

    public f5(j5 j5Var) {
        this.f73621c = j5Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ec
    public boolean a(KeyEvent keyEvent) {
        com.tencent.mm.plugin.appbrand.widget.input.g1 g1Var = this.f73621c.f74044i;
        if (g1Var != null) {
            return g1Var.f(keyEvent);
        }
        return false;
    }
}
