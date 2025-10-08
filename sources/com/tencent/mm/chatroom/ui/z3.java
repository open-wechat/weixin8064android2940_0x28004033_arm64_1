package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class z3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ManagerRoomByWeworkUI f61647d;

    public z3(ManagerRoomByWeworkUI managerRoomByWeworkUI) {
        this.f61647d = managerRoomByWeworkUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManagerRoomByWeworkUI", "onMenuItemClick click", null);
        ManagerRoomByWeworkUI managerRoomByWeworkUI = this.f61647d;
        WeworkRoomUpgradeResultUI.K6(managerRoomByWeworkUI);
        managerRoomByWeworkUI.finish();
        int i16 = managerRoomByWeworkUI.f60867f;
        if (i16 != 3) {
            ManagerRoomByWeworkUI.K6(managerRoomByWeworkUI.f60866e, i16, 0, 0);
            return true;
        }
        managerRoomByWeworkUI.M6(0);
        return true;
    }
}
