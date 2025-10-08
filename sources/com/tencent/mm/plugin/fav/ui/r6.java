package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class r6 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ FavTipsUI f95713d;

    public r6(FavTipsUI favTipsUI) {
        this.f95713d = favTipsUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f95713d.finish();
    }
}
