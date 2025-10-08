package com.tencent.mm.plugin.voip.widget;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class v implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoipScoreDialog f167155d;

    public v(VoipScoreDialog voipScoreDialog) {
        this.f167155d = voipScoreDialog;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        VoipScoreDialog voipScoreDialog = this.f167155d;
        VoipScoreDialog.K6(voipScoreDialog, 2);
        voipScoreDialog.finish();
    }
}
