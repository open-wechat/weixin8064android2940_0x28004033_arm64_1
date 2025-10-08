package com.tencent.mm.plugin.finder.ui;

import android.content.DialogInterface;

/* loaded from: classes2.dex */
public final class v implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ FinderActivityDescUI f122170d;

    public v(FinderActivityDescUI finderActivityDescUI) {
        this.f122170d = finderActivityDescUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f122170d.f120793u = null;
    }
}
