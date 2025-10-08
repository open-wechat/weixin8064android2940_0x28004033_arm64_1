package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class wb implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o60.a f176473d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f176474e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ yb f176475f;

    public wb(o60.a aVar, com.tencent.mm.ipcinvoker.r rVar, yb ybVar) {
        this.f176473d = aVar;
        this.f176474e = rVar;
        this.f176475f = ybVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ((q60.d) this.f176473d).a();
        com.tencent.mm.ipcinvoker.r rVar = this.f176474e;
        if (rVar != null) {
            rVar.a(this.f176475f.a("fail_cancel", null));
        }
    }
}
