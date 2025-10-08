package com.tencent.mm.plugin.appbrand.utils;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class u implements x3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f85325a;

    public u(Continuation continuation) {
        this.f85325a = continuation;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.x3
    public final void a(h4 result) {
        kotlin.jvm.internal.o.g(result, "result");
        this.f85325a.resumeWith(Result.m311constructorimpl(result));
    }
}
