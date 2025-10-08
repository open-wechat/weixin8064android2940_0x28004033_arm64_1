package com.tencent.mm.plugin.account.ui;

/* loaded from: classes7.dex */
public class mg implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegSetInfoUI f69705d;

    public mg(RegSetInfoUI regSetInfoUI) {
        this.f69705d = regSetInfoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        RegSetInfoUI regSetInfoUI = this.f69705d;
        regSetInfoUI.f69336w.requestFocus();
        regSetInfoUI.f69321e.clearFocus();
    }
}
