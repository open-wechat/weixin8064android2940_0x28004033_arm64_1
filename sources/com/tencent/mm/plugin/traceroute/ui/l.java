package com.tencent.mm.plugin.traceroute.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class l implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ NetworkDiagnoseIntroUI f165353d;

    public l(NetworkDiagnoseIntroUI networkDiagnoseIntroUI) {
        this.f165353d = networkDiagnoseIntroUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f165353d.finish();
        return true;
    }
}
