package com.tencent.mm.plugin.finder.live.plugin;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class po implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public static final po f107876d = new po();

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveH5HalfBubble", "dismiss half dialog", null);
    }
}
