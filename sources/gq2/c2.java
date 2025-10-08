package gq2;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class c2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f255373d;

    public c2(i2 i2Var) {
        this.f255373d = i2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        q1 q1Var = new q1(-1);
        i2 i2Var = this.f255373d;
        i2Var.C3(q1Var);
        com.tencent.mm.wallet_core.ui.r1.Y(i2Var.getActivity(), "https://kf.qq.com/touch/sappfaq/210406zmIFbI210406FFnEnI.html", true);
    }
}
