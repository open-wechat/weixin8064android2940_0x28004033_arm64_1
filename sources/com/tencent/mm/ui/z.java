package com.tencent.mm.ui;

import android.app.Dialog;

/* loaded from: classes10.dex */
public class z implements com.tencent.mm.ui.widget.dialog.n3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlertActivity f199300a;

    public z(AlertActivity alertActivity) {
        this.f199300a = alertActivity;
    }

    @Override // com.tencent.mm.ui.widget.dialog.n3
    public void a(Dialog dialog, int i16) {
        com.tencent.mm.ui.widget.dialog.n3 n3Var = this.f199300a.f184974h;
        if (n3Var != null) {
            n3Var.a(dialog, i16);
        }
    }
}
