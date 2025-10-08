package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.DialogInterface;
import wq4.r8;
import wq4.wi;

/* loaded from: classes13.dex */
public final class f5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wi f177052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k5 f177053e;

    public f5(wi wiVar, k5 k5Var) {
        this.f177052d = wiVar;
        this.f177053e = k5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        r8 r8Var = new r8();
        r8Var.f408841h = this.f177052d.f413425e;
        r8Var.f408840g = 2;
        this.f177053e.f177206f.r(r8Var);
        vj4.a.c(13);
    }
}
