package com.tencent.mm.plugin.finder.assist;

import android.content.DialogInterface;

/* loaded from: classes2.dex */
public final class q4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final q4 f97012d = new q4();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "dialog cancel", null);
        dialogInterface.dismiss();
    }
}
