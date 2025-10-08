package com.tencent.mm.plugin.record.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class i0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordMsgBaseUI f146192d;

    public i0(RecordMsgBaseUI recordMsgBaseUI) {
        this.f146192d = recordMsgBaseUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f146192d.finish();
        return true;
    }
}
