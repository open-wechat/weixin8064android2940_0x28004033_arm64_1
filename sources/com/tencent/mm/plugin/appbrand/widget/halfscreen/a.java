package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import com.tencent.mm.plugin.appbrand.k6;

/* loaded from: classes8.dex */
public final class a extends ge.g {
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(f fVar, k6 k6Var) {
        super(k6Var, null, true);
        this.this$0 = fVar;
    }

    @Override // ge.g, nb1.p
    public nb1.f getStatusBar() {
        return this.this$0.baseWindow.getStatusBar();
    }
}
