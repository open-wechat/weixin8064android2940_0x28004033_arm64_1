package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class s3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginHistoryUI f69812d;

    public s3(LoginHistoryUI loginHistoryUI) {
        this.f69812d = loginHistoryUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        LoginHistoryUI loginHistoryUI = this.f69812d;
        loginHistoryUI.M.a();
        LoginHistoryUI.M6(loginHistoryUI, loginHistoryUI.f69085y);
    }
}
