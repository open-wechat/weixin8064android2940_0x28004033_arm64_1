package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes6.dex */
public class cf implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsChatRoomMemberUI f158306d;

    public cf(SnsChatRoomMemberUI snsChatRoomMemberUI) {
        this.f158306d = snsChatRoomMemberUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$3");
        SnsChatRoomMemberUI snsChatRoomMemberUI = this.f158306d;
        snsChatRoomMemberUI.setResult(0);
        snsChatRoomMemberUI.finish();
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$3");
        return true;
    }
}
