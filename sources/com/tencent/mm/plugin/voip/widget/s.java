package com.tencent.mm.plugin.voip.widget;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class s implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoipScoreDialog f167152d;

    public s(VoipScoreDialog voipScoreDialog) {
        this.f167152d = voipScoreDialog;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f167152d.finish();
    }
}
