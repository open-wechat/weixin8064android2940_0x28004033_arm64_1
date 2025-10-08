package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.View;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public class y1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f169512d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f169513e;

    public y1(z1 z1Var, com.tencent.mm.ui.widget.dialog.i1 i1Var, View view) {
        this.f169512d = i1Var;
        this.f169513e = view;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f169512d;
        i1Var.o(null);
        i1Var.o(this.f169513e);
    }
}
