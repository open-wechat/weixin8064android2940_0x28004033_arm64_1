package com.tencent.mm.plugin.performance.diagnostic;

import android.widget.CompoundButton;

/* loaded from: classes6.dex */
public class w implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DiagnosticSettingsUI f144151a;

    public w(DiagnosticSettingsUI diagnosticSettingsUI) {
        this.f144151a = diagnosticSettingsUI;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        if (z16) {
            DiagnosticSettingsUI diagnosticSettingsUI = this.f144151a;
            diagnosticSettingsUI.z.setChecked(false);
            diagnosticSettingsUI.A.setChecked(false);
            diagnosticSettingsUI.B.setChecked(false);
        }
    }
}
