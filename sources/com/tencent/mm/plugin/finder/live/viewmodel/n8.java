package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class n8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q8 f110831d;

    public n8(q8 q8Var) {
        this.f110831d = q8Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        q8.B3(this.f110831d, false);
    }
}
