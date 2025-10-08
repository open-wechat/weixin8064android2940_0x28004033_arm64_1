package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.DialogInterface;
import wq4.ko;

/* loaded from: classes7.dex */
public final class n0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RealnameVerifySelectGuardianUI f169424d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ko f169425e;

    public n0(RealnameVerifySelectGuardianUI realnameVerifySelectGuardianUI, ko koVar) {
        this.f169424d = realnameVerifySelectGuardianUI;
        this.f169425e = koVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        RealnameVerifySelectGuardianUI.n7(this.f169424d, this.f169425e.f403296e);
    }
}
