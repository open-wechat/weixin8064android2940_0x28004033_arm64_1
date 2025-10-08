package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class t8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b9 f175312d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175313e;

    public t8(b9 b9Var, gj4.y2 y2Var) {
        this.f175312d = b9Var;
        this.f175313e = y2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f175312d.f174895a.j5(this.f175313e, "cancel", ph5.b1.d(new oh5.l("err_msg", "cancel")));
    }
}
