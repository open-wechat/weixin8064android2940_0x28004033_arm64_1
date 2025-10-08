package com.tencent.mm.plugin.fav.ui.detail;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class m0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f95165d;

    public m0(n0 n0Var) {
        this.f95165d = n0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        n0 n0Var = this.f95165d;
        vz1.o1.k(n0Var.f95169d.f95175e.f95043p.field_localId, new l0(this, tw4.e1.P(n0Var.f95169d.f95175e.getContext(), "", n0Var.f95169d.f95175e.getString(R.string.f46340t2), false, false, null)), 16);
    }
}
