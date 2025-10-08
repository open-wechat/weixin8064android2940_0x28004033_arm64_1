package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public final class l4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTimeLineSettingUI f88776d;

    public l4(BizTimeLineSettingUI bizTimeLineSettingUI) {
        this.f88776d = bizTimeLineSettingUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f88776d.O6();
    }
}
