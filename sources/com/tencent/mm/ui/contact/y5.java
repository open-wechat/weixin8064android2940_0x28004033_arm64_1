package com.tencent.mm.ui.contact;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class y5 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ModRemarkNameUI f194309d;

    public y5(ModRemarkNameUI modRemarkNameUI) {
        this.f194309d = modRemarkNameUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        ModRemarkNameUI modRemarkNameUI = this.f194309d;
        g4Var.f(1, modRemarkNameUI.getString(R.string.jo8));
        g4Var.f(2, modRemarkNameUI.getString(R.string.igh));
    }
}
