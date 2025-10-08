package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public final class mm implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d */
    public final /* synthetic */ om f124651d;

    public mm(om omVar) {
        this.f124651d = omVar;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        Window windowB;
        View decorView;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameTeamInputCoinValueBottomPage", "KeyboardHeightObserver " + i16 + ' ' + z16, null);
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f124651d.f198375d;
        if (v1Var == null || (windowB = v1Var.b()) == null || (decorView = windowB.getDecorView()) == null) {
            return;
        }
        decorView.setPadding(0, 0, 0, i16);
    }
}
