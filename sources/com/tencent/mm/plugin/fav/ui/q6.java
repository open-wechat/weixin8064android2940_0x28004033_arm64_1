package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class q6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavTipsUI f95673d;

    public q6(FavTipsUI favTipsUI) {
        this.f95673d = favTipsUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f95673d.finish();
    }
}
