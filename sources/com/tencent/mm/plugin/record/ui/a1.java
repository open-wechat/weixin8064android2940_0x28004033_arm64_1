package com.tencent.mm.plugin.record.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class a1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RecordMsgFileUI f146123d;

    public a1(RecordMsgFileUI recordMsgFileUI) {
        this.f146123d = recordMsgFileUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f146123d.finish();
        return true;
    }
}
