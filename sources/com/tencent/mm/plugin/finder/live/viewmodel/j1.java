package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class j1 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f110703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f110704e;

    public j1(kotlin.jvm.internal.c0 c0Var, l1 l1Var) {
        this.f110703d = c0Var;
        this.f110704e = l1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        b1 b1Var;
        if (this.f110703d.f292771d || (b1Var = this.f110704e.f110754f) == null) {
            return;
        }
        b1.Y2(b1Var, false, null, null, false, 0, 0L, 62, null);
    }
}
