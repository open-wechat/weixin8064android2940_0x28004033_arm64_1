package com.tencent.mm.plugin.fts.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class y implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ o60.v f130000d;

    /* renamed from: e */
    public final /* synthetic */ FTSAddWw f130001e;

    public y(FTSAddWw fTSAddWw, o60.v vVar) {
        this.f130001e = fTSAddWw;
        this.f130000d = vVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d((com.tencent.mm.modelbase.n1) this.f130000d);
        this.f130001e.L = null;
    }
}
