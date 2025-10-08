package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class h1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f110675d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f110676e;

    public h1(kotlin.jvm.internal.c0 c0Var, l1 l1Var) {
        this.f110675d = c0Var;
        this.f110676e = l1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f110675d.f292771d = true;
        this.f110676e.B3();
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22385, 6, Long.valueOf(System.currentTimeMillis()));
    }
}
