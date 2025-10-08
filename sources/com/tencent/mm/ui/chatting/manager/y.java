package com.tencent.mm.ui.chatting.manager;

import android.content.DialogInterface;
import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes.dex */
public final class y implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f189756d;

    public y(String str) {
        this.f189756d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        g0.INSTANCE.c(17509, 3, this.f189756d);
    }
}
