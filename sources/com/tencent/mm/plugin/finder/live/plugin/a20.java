package com.tencent.mm.plugin.finder.live.plugin;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class a20 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public static final a20 f105909d = new a20();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveOtherBubble", "cancel by user", null);
    }
}
