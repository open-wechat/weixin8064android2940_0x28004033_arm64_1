package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes10.dex */
public class j5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallTalkUI f134409d;

    public j5(IPCallTalkUI iPCallTalkUI) {
        this.f134409d = iPCallTalkUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        IPCallTalkUI iPCallTalkUI = this.f134409d;
        iPCallTalkUI.finish();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = iPCallTalkUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
