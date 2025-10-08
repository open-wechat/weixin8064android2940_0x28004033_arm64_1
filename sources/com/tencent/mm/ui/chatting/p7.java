package com.tencent.mm.ui.chatting;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class p7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingSendDataToDeviceUI f189839d;

    public p7(ChattingSendDataToDeviceUI chattingSendDataToDeviceUI) {
        this.f189839d = chattingSendDataToDeviceUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f189839d.finish();
    }
}
