package com.tencent.mm.ui.tools;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes13.dex */
public class c1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CountryCodeUI f197055d;

    public c1(CountryCodeUI countryCodeUI) {
        this.f197055d = countryCodeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        CountryCodeUI countryCodeUI = this.f197055d;
        countryCodeUI.hideVKB();
        Intent intent = new Intent();
        intent.putExtra("country_name", countryCodeUI.f196767i);
        intent.putExtra("couttry_code", countryCodeUI.f196768m);
        intent.putExtra("iso_code", countryCodeUI.f196769n);
        countryCodeUI.setResult(100, intent);
        countryCodeUI.finish();
        return true;
    }
}
