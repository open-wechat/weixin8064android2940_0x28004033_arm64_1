package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class o0 implements com.tencent.mm.plugin.appbrand.jsruntime.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f177682a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f1 f177683b;

    public o0(String str, f1 f1Var) {
        this.f177682a = str;
        this.f177683b = f1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.s
    public final void a(String str, String str2) {
        h0 h0Var = f1.f177608e;
        StringBuilder sb6 = new StringBuilder("engine ");
        String name = this.f177682a;
        sb6.append(name);
        sb6.append(" exception: ");
        sb6.append(str);
        sb6.append(" \nstackTrace:\n");
        sb6.append(str2);
        m2.e("MicroMsg.WebComponent", sb6.toString(), null);
        f1 f1Var = this.f177683b;
        kotlin.jvm.internal.o.f(name, "$name");
        kotlin.jvm.internal.o.d(str);
        f1Var.g(name, str, str2, 0, 0);
        this.f177683b.f177623b.a(b.D);
    }
}
