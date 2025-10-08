package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes13.dex */
public class m1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceConnectWifiUI f94017d;

    public m1(ExdeviceConnectWifiUI exdeviceConnectWifiUI) {
        this.f94017d = exdeviceConnectWifiUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ExdeviceConnectWifiUI exdeviceConnectWifiUI = this.f94017d;
        if (!exdeviceConnectWifiUI.f93681r) {
            Intent intent = new Intent();
            intent.putExtra("is_wifi_connected", exdeviceConnectWifiUI.D != s1.NO_WIFI_CONNECTED);
            exdeviceConnectWifiUI.setResult(0, intent);
            exdeviceConnectWifiUI.finish();
        }
        return false;
    }
}
