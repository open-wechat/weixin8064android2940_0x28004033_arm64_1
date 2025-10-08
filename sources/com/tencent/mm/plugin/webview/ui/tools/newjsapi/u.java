package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.DialogInterface;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class u implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176413d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176414e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f176415f;

    public u(gj4.j jVar, gj4.y2 y2Var, HashMap map) {
        this.f176413d = jVar;
        this.f176414e = y2Var;
        this.f176415f = map;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        gj4.g gVar = this.f176413d.f247399d;
        gj4.y2 y2Var = this.f176414e;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", this.f176415f);
    }
}
