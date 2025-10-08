package com.tencent.mm.plugin.websearch;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public final class j1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final j1 f171550d = new j1();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = a3.f181960a;
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
