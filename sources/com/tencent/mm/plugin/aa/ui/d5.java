package com.tencent.mm.plugin.aa.ui;

import android.view.View;

/* loaded from: classes7.dex */
public class d5 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f68420d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f68421e;

    public d5(LaunchAAUI launchAAUI, com.tencent.mm.ui.widget.dialog.i1 i1Var, View view) {
        this.f68420d = i1Var;
        this.f68421e = view;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f68420d;
        i1Var.o(null);
        i1Var.o(this.f68421e);
    }
}
