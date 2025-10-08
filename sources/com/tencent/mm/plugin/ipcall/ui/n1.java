package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes10.dex */
public class n1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallCountryCodeSelectUI f134470d;

    public n1(IPCallCountryCodeSelectUI iPCallCountryCodeSelectUI) {
        this.f134470d = iPCallCountryCodeSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        IPCallCountryCodeSelectUI iPCallCountryCodeSelectUI = this.f134470d;
        iPCallCountryCodeSelectUI.hideVKB();
        Intent intent = new Intent();
        intent.putExtra("country_name", iPCallCountryCodeSelectUI.f134112i);
        intent.putExtra("couttry_code", iPCallCountryCodeSelectUI.f134113m);
        iPCallCountryCodeSelectUI.setResult(100, intent);
        iPCallCountryCodeSelectUI.finish();
        return true;
    }
}
