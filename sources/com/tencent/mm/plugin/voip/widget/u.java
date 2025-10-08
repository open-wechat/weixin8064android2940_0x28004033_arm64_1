package com.tencent.mm.plugin.voip.widget;

import android.content.DialogInterface;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.g0;

/* loaded from: classes13.dex */
public class u implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoipScoreDialog f167154d;

    public u(VoipScoreDialog voipScoreDialog) {
        this.f167154d = voipScoreDialog;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws Resources.NotFoundException {
        VoipScoreDialog voipScoreDialog = this.f167154d;
        VoipScoreDialog.K6(voipScoreDialog, 3);
        com.tencent.mm.ui.widget.snackbar.j.a(voipScoreDialog, null, voipScoreDialog.getString(R.string.f49221kd4), new t(this));
        g0 g0Var = voipScoreDialog.f167088h;
        if (g0Var != null) {
            g0Var.dismiss();
        }
    }
}
