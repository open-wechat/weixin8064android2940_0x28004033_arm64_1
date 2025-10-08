package com.tencent.mm.plugin.fav.ui.detail;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes13.dex */
public class j2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2 f95152d;

    public j2(k2 k2Var) {
        this.f95152d = k2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        k2 k2Var = this.f95152d;
        r3 r3VarP = tw4.e1.P(k2Var.f95156d.f95163d.getContext(), "", k2Var.f95156d.f95163d.getString(R.string.f46340t2), false, false, null);
        long j16 = k2Var.f95156d.f95163d.f95091n.field_localId;
        vz1.o1.k(j16, new i2(this, r3VarP, j16, r14.field_id), 18);
    }
}
