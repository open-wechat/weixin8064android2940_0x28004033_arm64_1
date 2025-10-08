package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class t3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginHistoryUI f69831d;

    public t3(LoginHistoryUI loginHistoryUI) {
        this.f69831d = loginHistoryUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        LoginHistoryUI loginHistoryUI = this.f69831d;
        loginHistoryUI.M.a();
        LoginHistoryUI.M6(loginHistoryUI, loginHistoryUI.f69085y);
    }
}
