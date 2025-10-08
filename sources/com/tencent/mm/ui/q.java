package com.tencent.mm.ui;

import android.view.View;
import wq4.f96;

/* loaded from: classes9.dex */
public class q implements com.tencent.mm.plugin.newtips.model.a {

    /* renamed from: d, reason: collision with root package name */
    public final DoubleTabView f196360d;

    public q(DoubleTabView doubleTabView, String str) {
        this.f196360d = doubleTabView;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return "textstate_history";
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f196360d;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        DoubleTabView doubleTabView = this.f196360d;
        if (z16) {
            doubleTabView.f185048s = true;
            MMTabView mMTabView = doubleTabView.f185043n;
            if (mMTabView != null) {
                mMTabView.f185341e.setVisibility(0);
            }
        } else {
            doubleTabView.f185048s = false;
            MMTabView mMTabView2 = doubleTabView.f185043n;
            if (mMTabView2 != null) {
                mMTabView2.f185341e.setVisibility(4);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean k(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void l(boolean z16, com.tencent.mm.plugin.newtips.model.q qVar) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean m(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean n(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void p(com.tencent.mm.plugin.newtips.model.q qVar, boolean z16) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean q(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean r() {
        return false;
    }
}
