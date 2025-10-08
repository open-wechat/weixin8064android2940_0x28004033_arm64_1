package com.tencent.mm.plugin.shake.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class z0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShakeTvHistoryListUI f152608d;

    public z0(ShakeTvHistoryListUI shakeTvHistoryListUI) {
        this.f152608d = shakeTvHistoryListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ShakeTvHistoryListUI shakeTvHistoryListUI = this.f152608d;
        tw4.e1.J(shakeTvHistoryListUI.getContext(), true, shakeTvHistoryListUI.getString(R.string.j3l), "", shakeTvHistoryListUI.getString(R.string.i8e), shakeTvHistoryListUI.getString(R.string.f46319sg), new x0(this), new y0(this));
        return true;
    }
}
