package com.tencent.mm.plugin.performance.diagnostic;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class o implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DiagnosticSettingsUI f144143d;

    public o(DiagnosticSettingsUI diagnosticSettingsUI) {
        this.f144143d = diagnosticSettingsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f144143d.finish();
        return true;
    }
}
