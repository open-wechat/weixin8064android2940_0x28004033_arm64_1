package com.tencent.mm.plugin.webwx.ui;

import android.content.DialogInterface;
import wq4.gu3;

/* loaded from: classes7.dex */
public final class g0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q53.k f177817d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f177818e;

    public g0(q53.k kVar, k0 k0Var) {
        this.f177817d = kVar;
        this.f177818e = k0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        gu3 gu3Var = gu3.kKeepLoggedInEnabled;
        q53.k kVar = this.f177817d;
        q53.i.L(kVar, gu3Var);
        this.f177818e.F.setChecked(!r3.isChecked());
        kVar.N = true;
    }
}
