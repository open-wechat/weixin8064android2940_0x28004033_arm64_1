package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import com.tencent.wxmm.v2helper;

/* loaded from: classes13.dex */
public class zf implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ rz0.l1 f69999d;

    /* renamed from: e */
    public final /* synthetic */ ag f70000e;

    public zf(ag agVar, rz0.l1 l1Var) {
        this.f70000e = agVar;
        this.f69999d = l1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69999d);
        rg0.j1.d().s(v2helper.EMethodSetIosMicAbCheckOff, this.f70000e.f69417e);
    }
}
