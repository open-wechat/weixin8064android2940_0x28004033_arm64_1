package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes9.dex */
public final class wy implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ry f128230a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f128231b;

    public wy(ry ryVar, Context context) {
        this.f128230a = ryVar;
        this.f128231b = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f128230a.f127709d);
        oq4.l.j(this.f128231b, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
