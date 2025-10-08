package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public final class q4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTimeLineSettingUI f89123d;

    public q4(BizTimeLineSettingUI bizTimeLineSettingUI) {
        this.f89123d = bizTimeLineSettingUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f89123d.finish();
    }
}
