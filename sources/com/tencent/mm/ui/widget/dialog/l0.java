package com.tencent.mm.ui.widget.dialog;

import android.content.DialogInterface;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes6.dex */
public class l0 implements DialogInterface.OnShowListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f198508d;

    public l0(i1 i1Var) {
        this.f198508d = i1Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        RecyclerView recyclerView;
        i1 i1Var = this.f198508d;
        z0 z0Var = i1Var.f198455e;
        if (z0Var != null && !i1Var.N1) {
            z0Var.onShow();
        }
        if (i1Var.f198457f == null || i1Var.N1 || (recyclerView = i1Var.f198482w1) == null || recyclerView.getVisibility() != 0) {
            return;
        }
        ((com.tencent.mm.pluginsdk.forward.e) i1Var.f198457f).a();
    }
}
