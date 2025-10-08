package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class pi implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138686d;

    public pi(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI) {
        this.f138686d = luckyMoneyNotHookReceiveUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f138686d.finish();
    }
}
