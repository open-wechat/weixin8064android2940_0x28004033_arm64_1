package com.tencent.mm.plugin.finder.feed.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class oo implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectLocalFileRouterUI f104609d;

    public oo(SelectLocalFileRouterUI selectLocalFileRouterUI) {
        this.f104609d = selectLocalFileRouterUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        SelectLocalFileRouterUI selectLocalFileRouterUI = this.f104609d;
        AppCompatActivity context = selectLocalFileRouterUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        int i17 = SelectLocalFileRouterUI.f103903q;
        selectLocalFileRouterUI.P6(-201);
    }
}
