package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class vk implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ wk f138928d;

    public vk(wk wkVar) {
        this.f138928d = wkVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "dialog dismiss", null);
        this.f138928d.f138996e.finish();
    }
}
