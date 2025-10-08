package com.tencent.mm.plugin.finder.feed.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class jj implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSharePostUI f104458d;

    public jj(FinderSharePostUI finderSharePostUI) {
        this.f104458d = finderSharePostUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i16 = FinderSharePostUI.f103799y;
        this.f104458d.T6();
    }
}
