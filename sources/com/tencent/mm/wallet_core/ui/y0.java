package com.tencent.mm.wallet_core.ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class y0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f200913d;

    public y0(Context context) {
        this.f200913d = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Context context = this.f200913d;
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }
}
