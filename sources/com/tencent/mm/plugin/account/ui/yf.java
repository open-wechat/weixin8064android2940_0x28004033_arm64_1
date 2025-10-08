package com.tencent.mm.plugin.account.ui;

/* loaded from: classes13.dex */
public class yf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegSetInfoUI f69980d;

    public yf(RegSetInfoUI regSetInfoUI) {
        this.f69980d = regSetInfoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        RegSetInfoUI regSetInfoUI = this.f69980d;
        regSetInfoUI.f69322f.clearFocus();
        regSetInfoUI.f69322f.requestFocus();
    }
}
