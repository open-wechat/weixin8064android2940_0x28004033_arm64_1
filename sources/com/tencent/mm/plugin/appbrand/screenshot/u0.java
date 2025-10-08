package com.tencent.mm.plugin.appbrand.screenshot;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class u0 implements h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f83429a;

    public u0(Continuation continuation) {
        this.f83429a = continuation;
    }

    @Override // com.tencent.mm.plugin.appbrand.screenshot.h0
    public final void a(String enterPath) {
        kotlin.jvm.internal.o.g(enterPath, "enterPath");
        this.f83429a.resumeWith(Result.m311constructorimpl(enterPath));
    }
}
