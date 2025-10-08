package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class dg implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSettingMsgUI f121391d;

    public dg(FinderSettingMsgUI finderSettingMsgUI) {
        this.f121391d = finderSettingMsgUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = FinderSettingMsgUI.f121091i;
        FinderSettingMsgUI finderSettingMsgUI = this.f121391d;
        if (finderSettingMsgUI.isFinishing()) {
            return true;
        }
        finderSettingMsgUI.finish();
        return true;
    }
}
