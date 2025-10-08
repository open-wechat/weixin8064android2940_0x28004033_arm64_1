package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class e00 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f111636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f111637e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f111638f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p00 f111639g;

    public e00(boolean z16, Context context, String str, p00 p00Var) {
        this.f111636d = z16;
        this.f111637e = context;
        this.f111638f = str;
        this.f111639g = p00Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "download game dialog ok isInstall:" + this.f111636d, null);
        com.tencent.mm.plugin.finder.assist.b3 b3Var = com.tencent.mm.plugin.finder.assist.b3.f96532a;
        String str = this.f111638f;
        if (str == null) {
            str = "";
        }
        b3Var.c(this.f111637e, str);
        p00 p00Var = this.f111639g;
        if (p00Var != null) {
            p00Var.a(true);
        }
    }
}
