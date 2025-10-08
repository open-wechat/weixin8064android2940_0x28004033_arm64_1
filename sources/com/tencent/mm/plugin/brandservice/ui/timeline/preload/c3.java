package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f88840d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j3 f88841e;

    /* renamed from: f, reason: collision with root package name */
    public int f88842f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(j3 j3Var, Continuation continuation) {
        super(continuation);
        this.f88841e = j3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f88840d = obj;
        this.f88842f |= Integer.MIN_VALUE;
        return this.f88841e.c(null, this);
    }
}
