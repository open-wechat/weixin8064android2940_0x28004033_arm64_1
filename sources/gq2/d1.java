package gq2;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class d1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f255376d;

    public d1(j1 j1Var) {
        this.f255376d = j1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        q0 q0Var = new q0(-1);
        j1 j1Var = this.f255376d;
        j1Var.C3(q0Var);
        com.tencent.mm.wallet_core.ui.r1.Y(j1Var.getActivity(), "https://kf.qq.com/touch/sappfaq/210406zmIFbI210406FFnEnI.html", true);
    }
}
