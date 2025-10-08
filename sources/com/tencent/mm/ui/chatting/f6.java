package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class f6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i6 f188538d;

    public f6(i6 i6Var) {
        this.f188538d = i6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        Context context = this.f188538d.f189608b;
        if (context != null) {
            zi4.f fVar = new zi4.f(context);
            fVar.f445103b = "mmdownloadapp_tx3SGbyHv8FJrTQDWR";
            ((yi4.l) ((zi4.g) bv4.n0.c(zi4.g.class))).aa(fVar, null);
        }
    }
}
