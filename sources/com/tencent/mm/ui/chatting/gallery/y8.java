package com.tencent.mm.ui.chatting.gallery;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class y8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w9 f189551d;

    public y8(w9 w9Var) {
        this.f189551d = w9Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        if (dialogInterface != null) {
            dialogInterface.cancel();
        }
        ((rd5.t0) rd5.t0.f344539d).B(new x8(this.f189551d));
    }
}
