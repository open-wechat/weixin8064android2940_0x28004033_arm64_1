package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes9.dex */
public final class ty implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ry f127951a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f127952b;

    public ty(ry ryVar, Context context) {
        this.f127951a = ryVar;
        this.f127952b = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f127951a.f127709d);
        oq4.l.j(this.f127952b, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
