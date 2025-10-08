package com.tencent.mm.plugin.finder.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class nb implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPostRouterUI f121853d;

    public nb(FinderPostRouterUI finderPostRouterUI) {
        this.f121853d = finderPostRouterUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        FinderPostRouterUI finderPostRouterUI = this.f121853d;
        finderPostRouterUI.finish();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = finderPostRouterUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
