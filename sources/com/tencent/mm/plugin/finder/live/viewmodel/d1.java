package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class d1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f110566d;

    public d1(l1 l1Var) {
        this.f110566d = l1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        b1 b1Var = this.f110566d.f110754f;
        if (b1Var != null) {
            b1.Y2(b1Var, false, null, null, false, 0, 0L, 62, null);
        }
    }
}
