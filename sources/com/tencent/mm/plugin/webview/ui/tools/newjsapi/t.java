package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.DialogInterface;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class t implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176396d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176397e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f176398f;

    public t(gj4.j jVar, gj4.y2 y2Var, HashMap map) {
        this.f176396d = jVar;
        this.f176397e = y2Var;
        this.f176398f = map;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        gj4.g gVar = this.f176396d.f247399d;
        gj4.y2 y2Var = this.f176397e;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":dismiss", this.f176398f);
    }
}
