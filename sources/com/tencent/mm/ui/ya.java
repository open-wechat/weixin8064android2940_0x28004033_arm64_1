package com.tencent.mm.ui;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class ya implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f199274d;

    public ya(Activity activity) {
        this.f199274d = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        nb.d(this.f199274d, true, 3);
    }
}
