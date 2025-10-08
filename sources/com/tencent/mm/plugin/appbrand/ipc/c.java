package com.tencent.mm.plugin.appbrand.ipc;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c extends sg0.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f73984d;

    public c(Continuation continuation) {
        this.f73984d = continuation;
    }

    @Override // sg0.t
    public void b() {
        Result.Companion companion = Result.INSTANCE;
        this.f73984d.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
    }
}
