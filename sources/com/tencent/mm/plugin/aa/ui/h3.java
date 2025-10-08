package com.tencent.mm.plugin.aa.ui;

import android.view.View;

/* loaded from: classes7.dex */
public class h3 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f68479d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f68480e;

    public h3(LaunchAAUI launchAAUI, com.tencent.mm.ui.widget.dialog.i1 i1Var, View view) {
        this.f68479d = i1Var;
        this.f68480e = view;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f68479d;
        i1Var.o(null);
        i1Var.o(this.f68480e);
    }
}
