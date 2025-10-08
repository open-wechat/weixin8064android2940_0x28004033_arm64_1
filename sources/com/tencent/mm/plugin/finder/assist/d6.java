package com.tencent.mm.plugin.finder.assist;

import kotlin.Result;

/* loaded from: classes7.dex */
public final class d6 implements com.tencent.mm.plugin.appbrand.service.y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f96615a;

    public d6(kotlinx.coroutines.q qVar) {
        this.f96615a = qVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public final void a(h21.b5 b5Var) {
        this.f96615a.resumeWith(Result.m311constructorimpl(b5Var));
    }
}
