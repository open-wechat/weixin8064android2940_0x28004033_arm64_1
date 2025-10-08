package com.tencent.mm.plugin.traceroute.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ NetworkDiagnoseReportUI f165354d;

    public m(NetworkDiagnoseReportUI networkDiagnoseReportUI) {
        this.f165354d = networkDiagnoseReportUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f165354d.finish();
        return false;
    }
}
