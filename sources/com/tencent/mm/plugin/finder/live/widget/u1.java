package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class u1 implements com.tencent.mm.plugin.finder.view.v2 {

    /* renamed from: a */
    public final /* synthetic */ f2 f113255a;

    public u1(f2 f2Var) {
        this.f113255a = f2Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.v2
    public final void onDismiss() {
        f2 f2Var = this.f113255a;
        f2Var.f111751k.dead();
        f2Var.f111745e.clear();
    }
}
