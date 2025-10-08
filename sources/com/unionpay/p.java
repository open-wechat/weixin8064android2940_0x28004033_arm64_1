package com.unionpay;

import android.content.DialogInterface;

/* loaded from: classes11.dex */
public final class p implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ UPPayWapActivity f204692d;

    public p(UPPayWapActivity uPPayWapActivity) {
        this.f204692d = uPPayWapActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f204692d.f204658f.dismiss();
    }
}
