package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes9.dex */
public final class e9 implements com.tencent.mm.plugin.finder.view.v2 {

    /* renamed from: a */
    public final /* synthetic */ f9 f126212a;

    public e9(f9 f9Var) {
        this.f126212a = f9Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.v2
    public final void onDismiss() {
        f9 f9Var = this.f126212a;
        if (!f9Var.f126335m) {
            f9.B3(f9Var, 2);
        }
        f9Var.f126334i = null;
        if (f9Var.getActivity().isFinishing()) {
            return;
        }
        f9Var.getActivity().finish();
    }
}
