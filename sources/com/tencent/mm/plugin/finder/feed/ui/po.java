package com.tencent.mm.plugin.finder.feed.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class po implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectLocalFileRouterUI f104641d;

    public po(SelectLocalFileRouterUI selectLocalFileRouterUI) {
        this.f104641d = selectLocalFileRouterUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        int i17 = SelectLocalFileRouterUI.f103903q;
        this.f104641d.P6(-201);
    }
}
