package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class q implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseLoginVoiceUI f69768d;

    public q(BaseLoginVoiceUI baseLoginVoiceUI) {
        this.f69768d = baseLoginVoiceUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        BaseLoginVoiceUI.M6(this.f69768d);
    }
}
