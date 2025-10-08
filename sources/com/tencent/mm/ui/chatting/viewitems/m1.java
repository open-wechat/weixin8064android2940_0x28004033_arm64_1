package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;

/* loaded from: classes7.dex */
public class m1 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f191754d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f191755e;

    public m1(com.tencent.mm.ui.widget.dialog.i1 i1Var, View view) {
        this.f191754d = i1Var;
        this.f191755e = view;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f191754d;
        i1Var.o(null);
        i1Var.o(this.f191755e);
    }
}
