package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class l1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fq2.a f169013d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletPasswordSettingUI f169014e;

    public l1(WalletPasswordSettingUI walletPasswordSettingUI, fq2.a aVar) {
        this.f169014e = walletPasswordSettingUI;
        this.f169013d = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "user click the button to set system fingerprint", null);
        this.f169013d.v6(this.f169014e);
    }
}
