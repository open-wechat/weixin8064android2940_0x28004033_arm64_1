package com.tencent.mm.plugin.announcement;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class b0 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ RoomCardUI f70343d;

    public b0(RoomCardUI roomCardUI) {
        this.f70343d = roomCardUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f70343d.finish();
    }
}
