package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class e40 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g40 f111653d;

    public e40(g40 g40Var) {
        this.f111653d = g40Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = this.f111653d.f111863d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
