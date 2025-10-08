package com.tencent.mm.plugin.nearby.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class c1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbySayHiListUI f143303d;

    public c1(NearbySayHiListUI nearbySayHiListUI) {
        this.f143303d = nearbySayHiListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).ma(8L);
        NearbySayHiListUI nearbySayHiListUI = this.f143303d;
        tw4.e1.J(nearbySayHiListUI.getContext(), true, nearbySayHiListUI.getResources().getString(R.string.i8f), "", nearbySayHiListUI.getResources().getString(R.string.i8e), nearbySayHiListUI.getString(R.string.f46319sg), new a1(this), new b1(this));
        return true;
    }
}
