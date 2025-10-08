package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.DialogInterface;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class v implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176438e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f176439f;

    public v(gj4.j jVar, gj4.y2 y2Var, HashMap map) {
        this.f176437d = jVar;
        this.f176438e = y2Var;
        this.f176439f = map;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        gj4.g gVar = this.f176437d.f247399d;
        gj4.y2 y2Var = this.f176438e;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":no", this.f176439f);
    }
}
