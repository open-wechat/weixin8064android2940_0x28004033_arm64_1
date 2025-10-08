package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class u3 implements com.tencent.mm.plugin.finder.view.v2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g4 f117374a;

    public u3(g4 g4Var) {
        this.f117374a = g4Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.v2
    public final void onDismiss() {
        g4 g4Var = this.f117374a;
        if (g4Var.f116795m) {
            return;
        }
        g4.P3(g4Var, "cancel", 0, null, 0, null, 30, null);
    }
}
