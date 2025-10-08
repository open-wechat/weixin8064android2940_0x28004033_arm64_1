package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class x2 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175404d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175405e;

    public x2(y0 y0Var, gj4.y2 y2Var) {
        this.f175405e = y0Var;
        this.f175404d = y2Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f175405e.j5(this.f175404d, "share_weibo:not_bind_qq", null);
    }
}
