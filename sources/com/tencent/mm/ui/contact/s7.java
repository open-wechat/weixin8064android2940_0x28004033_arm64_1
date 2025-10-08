package com.tencent.mm.ui.contact;

import android.view.MenuItem;
import com.tencent.mm.ui.contact.OpenIMAddressUI;

/* loaded from: classes7.dex */
public class s7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ OpenIMAddressUI.OpenIMAddressUIFragment f194231d;

    public s7(OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment) {
        this.f194231d = openIMAddressUIFragment;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f194231d.finish();
        return true;
    }
}
