package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public final class o4 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTimeLineSettingUI f88804d;

    public o4(BizTimeLineSettingUI bizTimeLineSettingUI) {
        this.f88804d = bizTimeLineSettingUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f88804d.finish();
    }
}
