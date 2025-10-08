package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class g9 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f170260d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k9 f170261e;

    public g9(k9 k9Var, int i16) {
        this.f170261e = k9Var;
        this.f170260d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f170261e.f170350e.N6();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15443, 2, 1, Integer.valueOf(this.f170260d));
    }
}
