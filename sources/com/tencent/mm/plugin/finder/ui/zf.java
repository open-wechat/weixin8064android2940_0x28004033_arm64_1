package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class zf implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSettingMsgSayHiUI f122321d;

    public zf(FinderSettingMsgSayHiUI finderSettingMsgSayHiUI) {
        this.f122321d = finderSettingMsgSayHiUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = FinderSettingMsgSayHiUI.f121089f;
        FinderSettingMsgSayHiUI finderSettingMsgSayHiUI = this.f122321d;
        if (finderSettingMsgSayHiUI.isFinishing()) {
            return true;
        }
        finderSettingMsgSayHiUI.finish();
        return true;
    }
}
