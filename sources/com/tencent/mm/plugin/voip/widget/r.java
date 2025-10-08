package com.tencent.mm.plugin.voip.widget;

import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes13.dex */
public class r implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VoipScoreDialog f167151a;

    public r(VoipScoreDialog voipScoreDialog) {
        this.f167151a = voipScoreDialog;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        VoipScoreDialog voipScoreDialog = this.f167151a;
        VoipScoreDialog.K6(voipScoreDialog, 1);
        voipScoreDialog.finish();
    }
}
