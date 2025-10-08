package com.unionpay;

import android.content.DialogInterface;

/* loaded from: classes11.dex */
public final class o implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ UPPayWapActivity f204691d;

    public o(UPPayWapActivity uPPayWapActivity) {
        this.f204691d = uPPayWapActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = UPPayWapActivity.f204655o;
        this.f204691d.D6("cancel", null);
    }
}
