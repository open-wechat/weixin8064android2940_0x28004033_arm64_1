package com.tencent.mm.plugin.finder.live.view;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class z implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public static final z f110432d = new z();

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        k0.Companion.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(k0.TAG, "showAlertDialog dismiss", null);
    }
}
