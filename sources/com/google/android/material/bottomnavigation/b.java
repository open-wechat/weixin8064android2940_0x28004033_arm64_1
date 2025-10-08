package com.google.android.material.bottomnavigation;

import android.view.View;
import l0.u;

/* loaded from: classes12.dex */
public class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BottomNavigationMenuView f26060d;

    public b(BottomNavigationMenuView bottomNavigationMenuView) {
        this.f26060d = bottomNavigationMenuView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        u itemData = ((BottomNavigationItemView) view).getItemData();
        BottomNavigationMenuView bottomNavigationMenuView = this.f26060d;
        if (bottomNavigationMenuView.D.q(itemData, bottomNavigationMenuView.C, 0)) {
            return;
        }
        itemData.setChecked(true);
    }
}
