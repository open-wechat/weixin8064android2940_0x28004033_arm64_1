package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class d5 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131206d;

    public d5(com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        this.f131206d = q5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f131206d.a("cancel", null);
    }
}
