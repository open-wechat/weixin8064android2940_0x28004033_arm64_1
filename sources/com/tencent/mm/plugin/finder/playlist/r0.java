package com.tencent.mm.plugin.finder.playlist;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class r0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f115508d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t1 f115509e;

    /* renamed from: f, reason: collision with root package name */
    public int f115510f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(t1 t1Var, Continuation continuation) {
        super(continuation);
        this.f115509e = t1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f115508d = obj;
        this.f115510f |= Integer.MIN_VALUE;
        Object objA = t1.a(this.f115509e, null, this);
        return objA == uh5.a.f373049d ? objA : Result.m310boximpl(objA);
    }
}
