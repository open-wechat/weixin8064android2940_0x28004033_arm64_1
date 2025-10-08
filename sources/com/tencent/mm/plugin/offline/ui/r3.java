package com.tencent.mm.plugin.offline.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class r3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t3 f143911d;

    public r3(t3 t3Var) {
        this.f143911d = t3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialog, int i16) {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        dialog.dismiss();
        this.f143911d.f143927a.finish();
    }
}
