package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class i implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileRemitHistoryRecodUI f147368d;

    public i(MobileRemitHistoryRecodUI mobileRemitHistoryRecodUI) {
        this.f147368d = mobileRemitHistoryRecodUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f147368d.finish();
        return true;
    }
}
