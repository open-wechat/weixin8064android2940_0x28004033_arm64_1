package com.tencent.mm.plugin.webview.model;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class v2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f173083d;

    public v2(b3 b3Var) {
        this.f173083d = b3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        b3.a(this.f173083d);
    }
}
