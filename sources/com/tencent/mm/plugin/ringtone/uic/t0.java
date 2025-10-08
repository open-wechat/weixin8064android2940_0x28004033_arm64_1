package com.tencent.mm.plugin.ringtone.uic;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class t0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f149156d;

    public t0(v0 v0Var) {
        this.f149156d = v0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        jm3.f[] fVarArr = jm3.f.f281271d;
        v0 v0Var = this.f149156d;
        g4Var.f(0, v0Var.getContext().getString(R.string.ixu));
        jm3.f[] fVarArr2 = jm3.f.f281271d;
        g4Var.d(1, v0Var.getContext().getResources().getColor(R.color.f35373ac), v0Var.getContext().getString(R.string.f46338t0));
    }
}
