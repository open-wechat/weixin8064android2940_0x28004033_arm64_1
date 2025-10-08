package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class e8 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoomUpgradeUI f61218d;

    public e8(RoomUpgradeUI roomUpgradeUI) {
        this.f61218d = roomUpgradeUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        RoomUpgradeUI roomUpgradeUI = this.f61218d;
        if (roomUpgradeUI.f60963r != null) {
            rg0.j1.n().f345592b.d(roomUpgradeUI.f60963r);
            roomUpgradeUI.f60963r = null;
        }
        roomUpgradeUI.finish();
    }
}
