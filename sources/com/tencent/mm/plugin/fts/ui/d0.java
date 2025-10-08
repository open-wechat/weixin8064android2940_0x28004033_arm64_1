package com.tencent.mm.plugin.fts.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class d0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p53.q1 f129729d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FTSBaseMainUI f129730e;

    public d0(FTSBaseMainUI fTSBaseMainUI, p53.q1 q1Var) {
        this.f129730e = fTSBaseMainUI;
        this.f129729d = q1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f129729d);
        this.f129730e.E1 = null;
    }
}
