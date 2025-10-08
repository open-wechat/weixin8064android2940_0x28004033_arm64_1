package com.tencent.mm.plugin.offline.ui;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes10.dex */
public class n0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f143879d;

    public n0(a1 a1Var) {
        this.f143879d = a1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        ((sg4.i) ((tg4.k) bv4.n0.c(tg4.k.class))).aa().l(this.f143879d.f143781a, new Intent());
    }
}
