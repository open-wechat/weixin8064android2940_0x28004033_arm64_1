package com.tencent.mm.plugin.finder.feed;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class qg implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp2.m4 f102986d;

    public qg(pp2.m4 m4Var) {
        this.f102986d = m4Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f102986d.a(9);
    }
}
