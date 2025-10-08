package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class f8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoomUpgradeUI f61240d;

    public f8(RoomUpgradeUI roomUpgradeUI) {
        this.f61240d = roomUpgradeUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f61240d.finish();
    }
}
