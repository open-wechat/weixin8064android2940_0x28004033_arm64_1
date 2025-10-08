package com.tencent.mm.plugin.webwx.ui;

import android.content.DialogInterface;
import wq4.gu3;

/* loaded from: classes7.dex */
public final class e0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q53.k f177811d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f177812e;

    public e0(q53.k kVar, k0 k0Var) {
        this.f177811d = kVar;
        this.f177812e = k0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        gu3 gu3Var = gu3.kKeepLoggedInDisabled;
        q53.k kVar = this.f177811d;
        q53.i.L(kVar, gu3Var);
        kVar.N = false;
        this.f177812e.F.setChecked(!r1.isChecked());
    }
}
