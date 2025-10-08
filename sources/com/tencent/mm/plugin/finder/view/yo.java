package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public final class yo implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d */
    public final /* synthetic */ ap f125393d;

    public yo(ap apVar) {
        this.f125393d = apVar;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        Window windowB;
        View decorView;
        ap apVar = this.f125393d;
        com.tencent.mm.sdk.platformtools.m2.j(apVar.f123827f, "KeyboardHeightObserver " + i16 + ' ' + z16, null);
        com.tencent.mm.ui.widget.dialog.v1 v1Var = apVar.f198375d;
        if (v1Var == null || (windowB = v1Var.b()) == null || (decorView = windowB.getDecorView()) == null) {
            return;
        }
        decorView.setPadding(0, 0, 0, i16);
    }
}
