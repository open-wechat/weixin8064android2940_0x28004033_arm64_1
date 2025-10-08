package com.tencent.mm.plugin.fav.ui.detail;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class f1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g1 f95127d;

    public f1(g1 g1Var) {
        this.f95127d = g1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        g1 g1Var = this.f95127d;
        vz1.o1.k(g1Var.f95133d.f95140d.f95057s.field_localId, new e1(this, tw4.e1.P(g1Var.f95133d.f95140d.getContext(), "", g1Var.f95133d.f95140d.getString(R.string.t2), false, false, null)), 19);
    }
}
