package com.tencent.mm.plugin.shake.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class o0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShakeSayHiListUI f152563d;

    public o0(ShakeSayHiListUI shakeSayHiListUI) {
        this.f152563d = shakeSayHiListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ShakeSayHiListUI shakeSayHiListUI = this.f152563d;
        tw4.e1.J(shakeSayHiListUI.getContext(), true, shakeSayHiListUI.getString(R.string.i8f), "", shakeSayHiListUI.getString(R.string.i8e), shakeSayHiListUI.getString(R.string.f46319sg), new m0(this), new n0(this));
        return true;
    }
}
