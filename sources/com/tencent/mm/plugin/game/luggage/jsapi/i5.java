package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class i5 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131267d;

    public i5(com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        this.f131267d = q5Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f131267d.a(null, null);
    }
}
