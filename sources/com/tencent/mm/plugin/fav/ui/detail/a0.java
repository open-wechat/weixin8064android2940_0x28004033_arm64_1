package com.tencent.mm.plugin.fav.ui.detail;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class a0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b0 f95096d;

    public a0(b0 b0Var) {
        this.f95096d = b0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        b0 b0Var = this.f95096d;
        vz1.o1.k(b0Var.f95100d.f95108g.F.field_localId, new z(this, tw4.e1.P(b0Var.f95100d.f95108g.getContext(), "", b0Var.f95100d.f95108g.getString(R.string.t2), false, false, null)), 15);
    }
}
