package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class c1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f110523d;

    public c1(kotlin.jvm.internal.c0 c0Var) {
        this.f110523d = c0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f110523d.f292771d = true;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22385, 8, Long.valueOf(System.currentTimeMillis()));
    }
}
