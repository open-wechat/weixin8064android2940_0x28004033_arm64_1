package com.tencent.mm.plugin.finder.activity.uic;

import android.content.DialogInterface;

/* loaded from: classes2.dex */
public final class k implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f96412d;

    public k(o oVar) {
        this.f96412d = oVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f96412d.M = null;
    }
}
