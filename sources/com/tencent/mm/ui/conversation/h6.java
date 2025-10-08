package com.tencent.mm.ui.conversation;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class h6 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i6 f194847d;

    public h6(i6 i6Var) {
        this.f194847d = i6Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        nt0.n8.e().d(this.f194847d.f194865d.f195132m);
        if (cw3.q0.c() != null) {
            ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).O0();
        }
    }
}
