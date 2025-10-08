package com.tencent.mm.plugin.finder.live.widget;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class f00 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p00 f111738d;

    public f00(p00 p00Var) {
        this.f111738d = p00Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "download game dialog cancel", null);
        dialogInterface.dismiss();
        p00 p00Var = this.f111738d;
        if (p00Var != null) {
            p00Var.a(false);
        }
    }
}
