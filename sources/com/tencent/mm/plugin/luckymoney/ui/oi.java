package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class oi implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138637d;

    public oi(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI) {
        this.f138637d = luckyMoneyNotHookReceiveUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNotHookReceiveUI", "click AlertDialog", null);
        this.f138637d.finish();
    }
}
