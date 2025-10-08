package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class r implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseLoginVoiceUI f69787d;

    public r(BaseLoginVoiceUI baseLoginVoiceUI) {
        this.f69787d = baseLoginVoiceUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        BaseLoginVoiceUI baseLoginVoiceUI = this.f69787d;
        baseLoginVoiceUI.R6(baseLoginVoiceUI.f69015u);
    }
}
