package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class sq implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f108310d;

    public sq(nr nrVar) {
        this.f108310d = nrVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = this.f108310d.f3734d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
