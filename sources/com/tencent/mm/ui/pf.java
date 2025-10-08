package com.tencent.mm.ui;

import android.view.animation.AnimationUtils;
import com.tencent.mm.ui.base.OnLayoutChangedLinearLayout;

/* loaded from: classes9.dex */
public class pf implements tw4.y8 {

    /* renamed from: a */
    public final /* synthetic */ NewChattingTabUI f196353a;

    public pf(NewChattingTabUI newChattingTabUI) {
        this.f196353a = newChattingTabUI;
    }

    @Override // tw4.y8
    public void a() {
        NewChattingTabUI newChattingTabUI = this.f196353a;
        if (newChattingTabUI.f185454s == null) {
            newChattingTabUI.f185454s = AnimationUtils.loadAnimation(newChattingTabUI.f185436a, nc.f196245a);
            newChattingTabUI.f185454s.setAnimationListener(new nf(this));
        }
        if (newChattingTabUI.f185445j) {
            newChattingTabUI.f185438c.setOndispatchDraw(new of(this));
            newChattingTabUI.f185445j = false;
        } else {
            NewChattingTabUI.b(newChattingTabUI);
            NewChattingTabUI.c(newChattingTabUI);
        }
        OnLayoutChangedLinearLayout onLayoutChangedLinearLayout = newChattingTabUI.f185441f;
        if (onLayoutChangedLinearLayout != null) {
            onLayoutChangedLinearLayout.f186090d = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "klem CHATTING ONLAYOUT ", null);
    }
}
