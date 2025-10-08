package com.tencent.mm.plugin.record.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class w1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordMsgImageUI f146384d;

    public w1(RecordMsgImageUI recordMsgImageUI) {
        this.f146384d = recordMsgImageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = RecordMsgImageUI.K;
        this.f146384d.L6();
        return true;
    }
}
