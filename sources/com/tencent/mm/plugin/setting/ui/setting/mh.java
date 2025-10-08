package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public class mh implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ rz0.q1 f151820d;

    public mh(nh nhVar, rz0.q1 q1Var) {
        this.f151820d = q1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f151820d);
    }
}
