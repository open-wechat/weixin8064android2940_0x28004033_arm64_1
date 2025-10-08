package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes7.dex */
public final class fd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s65.f6 f121549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121550e;

    public fd(s65.f6 f6Var, FinderSelectCoverUI finderSelectCoverUI) {
        this.f121549d = f6Var;
        this.f121550e = finderSelectCoverUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s65.f6 f6Var = this.f121549d;
        if (f6Var.getTextEditView().getVisibility() == 0) {
            if (f6Var.getTextEditView().getAnimation() == null || (f6Var.getTextEditView().getAnimation().hasStarted() && f6Var.getTextEditView().getAnimation().hasEnded())) {
                f6Var.getTextEditView().requestFocus();
                MMActivity.showVKB(this.f121550e);
            }
        }
    }
}
