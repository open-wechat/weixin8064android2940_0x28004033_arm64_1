package com.tencent.mm.plugin.setting.ui.setting;

import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class jo implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UnfamiliarContactDetailUI f151719d;

    public jo(UnfamiliarContactDetailUI unfamiliarContactDetailUI) {
        this.f151719d = unfamiliarContactDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws Resources.NotFoundException {
        UnfamiliarContactDetailUI unfamiliarContactDetailUI = this.f151719d;
        unfamiliarContactDetailUI.A = !unfamiliarContactDetailUI.A;
        unfamiliarContactDetailUI.f151362v.clear();
        UnfamiliarContactDetailUI.K6(unfamiliarContactDetailUI, unfamiliarContactDetailUI.A);
        if (unfamiliarContactDetailUI.A) {
            unfamiliarContactDetailUI.f151354n.setEnabled(false);
            unfamiliarContactDetailUI.f151355o.setEnabled(false);
            unfamiliarContactDetailUI.updateOptionMenuText(1, unfamiliarContactDetailUI.getString(R.string.k2k));
        } else {
            unfamiliarContactDetailUI.updateOptionMenuText(1, unfamiliarContactDetailUI.getString(R.string.k2q));
        }
        wo woVar = unfamiliarContactDetailUI.f151358r;
        if (woVar != null) {
            woVar.notifyDataSetChanged();
        }
        return true;
    }
}
