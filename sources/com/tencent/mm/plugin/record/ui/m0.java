package com.tencent.mm.plugin.record.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class m0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordMsgDetailUI f146227d;

    public m0(RecordMsgDetailUI recordMsgDetailUI) {
        this.f146227d = recordMsgDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f146227d.finish();
        return true;
    }
}
