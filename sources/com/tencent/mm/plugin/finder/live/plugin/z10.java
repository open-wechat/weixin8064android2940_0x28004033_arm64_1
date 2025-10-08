package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;

/* loaded from: classes.dex */
public final class z10 implements com.tencent.mm.plugin.appbrand.service.y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f109200a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f109201b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ qd2.b0 f109202c;

    public z10(kotlin.jvm.internal.h0 h0Var, Context context, qd2.b0 b0Var) {
        this.f109200a = h0Var;
        this.f109201b = context;
        this.f109202c = b0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public final void a(h21.b5 b5Var) {
        ah0.v.V(new y10(this.f109200a, b5Var, this.f109201b, this.f109202c));
    }
}
