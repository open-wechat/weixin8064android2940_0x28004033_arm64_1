package com.tencent.mm.plugin.fav.ui.detail;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class o1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f95176d;

    public o1(p1 p1Var) {
        this.f95176d = p1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        p1 p1Var = this.f95176d;
        vz1.o1.k(p1Var.f95179d.f95183d.f95069q, new n1(this, tw4.e1.P(p1Var.f95179d.f95183d.getContext(), "", p1Var.f95179d.f95183d.getString(R.string.f46340t2), false, false, null)), 17);
    }
}
