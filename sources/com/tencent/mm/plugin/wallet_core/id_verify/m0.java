package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.DialogInterface;
import wq4.ko;

/* loaded from: classes7.dex */
public final class m0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RealnameVerifySelectGuardianUI f169397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ko f169398e;

    public m0(RealnameVerifySelectGuardianUI realnameVerifySelectGuardianUI, ko koVar) {
        this.f169397d = realnameVerifySelectGuardianUI;
        this.f169398e = koVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        RealnameVerifySelectGuardianUI.n7(this.f169397d, this.f169398e.f403296e);
    }
}
