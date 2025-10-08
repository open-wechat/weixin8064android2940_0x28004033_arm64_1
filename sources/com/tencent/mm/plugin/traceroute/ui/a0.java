package com.tencent.mm.plugin.traceroute.ui;

import android.content.DialogInterface;

/* loaded from: classes11.dex */
public class a0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NetworkDiagnoseUI f165343d;

    public a0(NetworkDiagnoseUI networkDiagnoseUI) {
        this.f165343d = networkDiagnoseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        NetworkDiagnoseUI networkDiagnoseUI = this.f165343d;
        networkDiagnoseUI.f165340m.d();
        ba4.m mVar = networkDiagnoseUI.f165337g;
        if (mVar != null) {
            mVar.d();
        }
        networkDiagnoseUI.finish();
    }
}
