package com.tencent.mm.plugin.emoji.model;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class j implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f92170d;

    public j(l lVar) {
        this.f92170d = lVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        kotlinx.coroutines.y0.e(this.f92170d.f92179d, null, 1, null);
    }
}
