package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class e1 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f110600d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f110601e;

    public e1(kotlin.jvm.internal.c0 c0Var, l1 l1Var) {
        this.f110600d = c0Var;
        this.f110601e = l1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        b1 b1Var;
        if (this.f110600d.f292771d || (b1Var = this.f110601e.f110754f) == null) {
            return;
        }
        b1.Y2(b1Var, false, null, null, false, 0, 0L, 62, null);
    }
}
