package com.tencent.mm.plugin.webwx.ui;

import android.content.DialogInterface;
import com.tencent.mm.modelsimple.s1;

/* loaded from: classes6.dex */
public final class b0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q53.k f177804d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f177805e;

    public b0(q53.k kVar, k0 k0Var) {
        this.f177804d = kVar;
        this.f177805e = k0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        s1 s1Var = s1.f67265f;
        q53.k kVar = this.f177804d;
        q53.i.K(kVar, s1Var);
        this.f177805e.D.setChecked(!r3.isChecked());
        kVar.L = true;
    }
}
