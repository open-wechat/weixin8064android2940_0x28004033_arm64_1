package com.tencent.mm.plugin.appbrand.task;

import kotlin.Result;

/* loaded from: classes.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f83829d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(kotlinx.coroutines.q qVar) {
        super(0);
        this.f83829d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        Result.Companion companion = Result.INSTANCE;
        oh5.f0 f0Var = oh5.f0.f319900a;
        ((kotlinx.coroutines.r) this.f83829d).resumeWith(Result.m311constructorimpl(f0Var));
        return f0Var;
    }
}
