package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ya implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsAddressUI f194313d;

    public ya(SnsAddressUI snsAddressUI) {
        this.f194313d = snsAddressUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent();
        SnsAddressUI snsAddressUI = this.f194313d;
        ArrayList arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1((String[]) snsAddressUI.D.toArray(new String[0]));
        if (arrayListP1 == null || arrayListP1.size() == 0) {
            intent.putExtra("Select_Contact", "");
        } else {
            intent.putExtra("Select_Contact", com.tencent.mm.sdk.platformtools.x8.c1(arrayListP1, ","));
        }
        snsAddressUI.setResult(-1, intent);
        snsAddressUI.finish();
        com.tencent.mm.sdk.platformtools.x3.i(new xa(this), 100L);
        snsAddressUI.hideVKB();
        return true;
    }
}
