package com.tencent.mm.plugin.aa.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes7.dex */
public class t5 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68598d;

    public t5(LaunchAAUI launchAAUI) {
        this.f68598d = launchAAUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i16 = LaunchAAUI.K1;
        LaunchAAUI launchAAUI = this.f68598d;
        launchAAUI.z7();
        launchAAUI.q7(launchAAUI.L, launchAAUI.M);
        launchAAUI.W6(6);
        launchAAUI.s7();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
