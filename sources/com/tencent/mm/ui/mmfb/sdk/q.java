package com.tencent.mm.ui.mmfb.sdk;

import android.content.DialogInterface;

/* loaded from: classes11.dex */
public class q implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f196081d;

    public q(r rVar) {
        this.f196081d = rVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        s sVar;
        r rVar = this.f196081d;
        if (!rVar.f196082a || (sVar = rVar.f196083b) == null) {
            return;
        }
        sVar.f196086e.onCancel();
        rVar.f196083b.dismiss();
    }
}
