package com.tencent.mm.plugin.fav.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes7.dex */
public class k1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f95538d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnClickListener f95539e;

    public k1(Context context, DialogInterface.OnClickListener onClickListener) {
        this.f95538d = context;
        this.f95539e = onClickListener;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws ClassNotFoundException {
        Intent intent = new Intent();
        intent.putExtra("key_enter_fav_cleanui_from", 3);
        vz1.o1.C0(this.f95538d, ".ui.FavCleanUI", intent, null);
        dialogInterface.dismiss();
        DialogInterface.OnClickListener onClickListener = this.f95539e;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, -2);
        }
    }
}
