package com.tencent.mm.plugin.account.ui;

/* loaded from: classes7.dex */
public class l4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginHistoryUI f69675d;

    public l4(LoginHistoryUI loginHistoryUI) {
        this.f69675d = loginHistoryUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LoginHistoryUI loginHistoryUI = this.f69675d;
        loginHistoryUI.finish();
        loginHistoryUI.overridePendingTransition(-1, -1);
    }
}
