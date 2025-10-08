package com.tencent.mm.plugin.brandservice.ui.userinfo.ui;

import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;

/* loaded from: classes4.dex */
public final class c extends qb3.a {

    /* renamed from: d */
    public final int f89197d;

    /* renamed from: e */
    public int f89198e = (int) (System.currentTimeMillis() / 1000);

    public c(int i16) {
        this.f89197d = i16;
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        h2 h2VarB = q2.b(0, 0, null, 7, null);
        us4.i.d(scope, null, new b(request, this, h2VarB, null), 1, null);
        return h2VarB;
    }
}
