package com.tencent.mm.plugin.account.ui;

import android.view.View;

/* loaded from: classes13.dex */
public class qg implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegSetInfoUI f69784d;

    public qg(RegSetInfoUI regSetInfoUI) {
        this.f69784d = regSetInfoUI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        if (z16) {
            RegSetInfoUI regSetInfoUI = this.f69784d;
            regSetInfoUI.L = true;
            regSetInfoUI.V.c(200L, 200L);
        }
    }
}
