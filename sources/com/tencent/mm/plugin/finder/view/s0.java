package com.tencent.mm.plugin.finder.view;

import android.view.View;

/* loaded from: classes.dex */
public final class s0 implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f124971d;

    public s0(u0 u0Var) {
        this.f124971d = u0Var;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        u0 u0Var = this.f124971d;
        com.tencent.mm.sdk.platformtools.m2.j(u0Var.I, "KeyboardHeightObserver " + i16 + ' ' + z16, null);
        View view = u0Var.f198618f;
        if (view != null) {
            view.setPadding(0, 0, 0, i16);
        }
    }
}
