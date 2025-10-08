package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.DialogInterface;
import wq4.l30;
import wq4.r8;
import wq4.wi;

/* loaded from: classes13.dex */
public final class h5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wi f177086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l30 f177087e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k5 f177088f;

    public h5(wi wiVar, l30 l30Var, k5 k5Var) {
        this.f177086d = wiVar;
        this.f177087e = l30Var;
        this.f177088f = k5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        r8 r8Var = new r8();
        r8Var.f408841h = this.f177086d.f413425e;
        r8Var.f408849s = this.f177087e.f403708g;
        r8Var.f408840g = 4;
        this.f177088f.f177206f.r(r8Var);
        vj4.a.c(13);
    }
}
