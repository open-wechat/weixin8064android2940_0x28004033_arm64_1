package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class s3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizTimeLineNewMsgUI f89142d;

    public s3(BizTimeLineNewMsgUI bizTimeLineNewMsgUI) {
        this.f89142d = bizTimeLineNewMsgUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f89142d.finish();
        return true;
    }
}
