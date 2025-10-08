package com.tencent.mm.plugin.finder.ui;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class kc implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public static final kc f121752d = new kc();

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelectCoverHelper", "ITEM_ID_CLEAR_PHOTO dismiss", null);
    }
}
