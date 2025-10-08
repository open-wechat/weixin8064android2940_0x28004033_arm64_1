package com.tencent.mm.plugin.finder.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class ob implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPostRouterUI f121884d;

    public ob(FinderPostRouterUI finderPostRouterUI) {
        this.f121884d = finderPostRouterUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f121884d.finish();
    }
}
