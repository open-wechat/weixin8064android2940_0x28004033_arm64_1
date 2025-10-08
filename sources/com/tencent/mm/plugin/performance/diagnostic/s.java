package com.tencent.mm.plugin.performance.diagnostic;

import android.widget.CompoundButton;

/* loaded from: classes6.dex */
public class s implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DiagnosticSettingsUI f144147a;

    public s(DiagnosticSettingsUI diagnosticSettingsUI) {
        this.f144147a = diagnosticSettingsUI;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        if (z16) {
            DiagnosticSettingsUI diagnosticSettingsUI = this.f144147a;
            diagnosticSettingsUI.g.setChecked(false);
            diagnosticSettingsUI.h.setChecked(false);
            diagnosticSettingsUI.i.setChecked(false);
        }
    }
}
