package com.tencent.mm.plugin.performance.diagnostic;

import android.widget.CompoundButton;

/* loaded from: classes6.dex */
public class q implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DiagnosticSettingsUI f144145a;

    public q(DiagnosticSettingsUI diagnosticSettingsUI) {
        this.f144145a = diagnosticSettingsUI;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        if (z16) {
            this.f144145a.m.setChecked(false);
        }
    }
}
