package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class e7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f110626d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w7 f110627e;

    public e7(boolean z16, w7 w7Var) {
        this.f110626d = z16;
        this.f110627e = w7Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        w7.N3(this.f110627e, this.f110626d, true);
    }
}
