package com.tencent.mm.plugin.aa.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class c2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f68398d;

    public c2(d2 d2Var) {
        this.f68398d = d2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        d2 d2Var = this.f68398d;
        LaunchAABeforeUI.F6(d2Var.f68408d, true);
        d2Var.f68408d.finish();
    }
}
