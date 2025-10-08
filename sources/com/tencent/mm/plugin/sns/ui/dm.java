package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class dm implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsPermissionUI f158414d;

    public dm(SnsPermissionUI snsPermissionUI) {
        this.f158414d = snsPermissionUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI$1");
        SnsPermissionUI snsPermissionUI = this.f158414d;
        snsPermissionUI.hideVKB();
        snsPermissionUI.setResult(-1, new Intent());
        snsPermissionUI.finish();
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI$1");
        return true;
    }
}
