package com.tencent.mm.plugin.mmsight.ui;

import android.view.MenuItem;

/* loaded from: classes8.dex */
public class k0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMSightRecordViewTestUI f140557d;

    public k0(MMSightRecordViewTestUI mMSightRecordViewTestUI) {
        this.f140557d = mMSightRecordViewTestUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f140557d.finish();
        return false;
    }
}
