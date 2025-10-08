package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.DialogInterface;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class s implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176371d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176372e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f176373f;

    public s(gj4.j jVar, gj4.y2 y2Var, HashMap map) {
        this.f176371d = jVar;
        this.f176372e = y2Var;
        this.f176373f = map;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        gj4.g gVar = this.f176371d.f247399d;
        gj4.y2 y2Var = this.f176372e;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":cancelled", this.f176373f);
    }
}
