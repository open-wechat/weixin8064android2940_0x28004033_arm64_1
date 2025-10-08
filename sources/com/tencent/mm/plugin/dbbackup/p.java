package com.tencent.mm.plugin.dbbackup;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class p implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ DBRecoveryUI f91509d;

    public p(DBRecoveryUI dBRecoveryUI) {
        this.f91509d = dBRecoveryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        DBRecoveryUI dBRecoveryUI = this.f91509d;
        if (dBRecoveryUI.f91428p) {
            dBRecoveryUI.K6();
            return true;
        }
        dBRecoveryUI.finish();
        return true;
    }
}
