package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes.dex */
public final class dm implements com.tencent.mm.ui.widget.dialog.e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fm f111609a;

    public dm(fm fmVar) {
        this.f111609a = fmVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public final void onDismiss() {
        f12.a1 a1Var = (f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class));
        fm fmVar = this.f111609a;
        a1Var.Ra(fmVar);
        com.tencent.mm.ui.widget.dialog.e2 e2Var = fmVar.f111820J;
        if (e2Var != null) {
            e2Var.onDismiss();
        }
    }
}
