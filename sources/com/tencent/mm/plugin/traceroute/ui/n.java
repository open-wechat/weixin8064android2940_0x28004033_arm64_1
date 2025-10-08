package com.tencent.mm.plugin.traceroute.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class n implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ NetworkDiagnoseReportUI f165355d;

    public n(NetworkDiagnoseReportUI networkDiagnoseReportUI) {
        this.f165355d = networkDiagnoseReportUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f165355d.finish();
        return true;
    }
}
