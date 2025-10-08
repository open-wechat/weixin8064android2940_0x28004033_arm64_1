package com.tencent.mm.plugin.performance.diagnostic;

import android.widget.CompoundButton;

/* loaded from: classes6.dex */
public class u implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DiagnosticSettingsUI f144149a;

    public u(DiagnosticSettingsUI diagnosticSettingsUI) {
        this.f144149a = diagnosticSettingsUI;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        if (z16) {
            this.f144149a.C.setChecked(false);
        }
    }
}
