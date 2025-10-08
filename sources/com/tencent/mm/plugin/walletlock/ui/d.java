package com.tencent.mm.plugin.walletlock.ui;

import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.WCPaySaftyClickReportStruct;
import com.tencent.mm.plugin.walletlock.model.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.Preference;
import sg4.i;
import tg4.k;

/* loaded from: classes10.dex */
public class d implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Preference f171364d;

    /* renamed from: e */
    public final /* synthetic */ WalletLockSettingUI f171365e;

    public d(WalletLockSettingUI walletLockSettingUI, Preference preference) {
        this.f171365e = walletLockSettingUI;
        this.f171364d = preference;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = WalletLockSettingUI.f171347u;
        WalletLockSettingUI walletLockSettingUI = this.f171365e;
        walletLockSettingUI.N6();
        walletLockSettingUI.O6(this.f171364d, true, true);
        walletLockSettingUI.getClass();
        if (l.instance.h() == 0) {
            return;
        }
        m2.j("MicroMsg.WalletLockSettingUI", "request close wallet lock", null);
        ((i) ((k) n0.c(k.class))).aa().d(walletLockSettingUI, 3);
        WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct = new WCPaySaftyClickReportStruct();
        wCPaySaftyClickReportStruct.f59182d = 14L;
        wCPaySaftyClickReportStruct.f59183e = 1L;
        wCPaySaftyClickReportStruct.k();
    }
}
