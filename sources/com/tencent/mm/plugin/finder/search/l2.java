package com.tencent.mm.plugin.finder.search;

import android.content.DialogInterface;

/* loaded from: classes2.dex */
public final class l2 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f118323d;

    public l2(p2 p2Var) {
        this.f118323d = p2Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f118323d.f118371b = null;
    }
}
