package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class k10 implements p00 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k20 f112256a;

    public k10(k20 k20Var) {
        this.f112256a = k20Var;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.p00
    public void a(boolean z16) {
        k20 k20Var = this.f112256a;
        k20Var.I = false;
        if (z16) {
            k20Var.g(0);
        } else {
            k20Var.g(1);
        }
        k20Var.t();
    }
}
