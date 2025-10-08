package com.tencent.mm.plugin.finder.playlist;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class g2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f115406d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q2 f115407e;

    /* renamed from: f, reason: collision with root package name */
    public int f115408f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(q2 q2Var, Continuation continuation) {
        super(continuation);
        this.f115407e = q2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f115406d = obj;
        this.f115408f |= Integer.MIN_VALUE;
        Object objA = q2.a(this.f115407e, this);
        return objA == uh5.a.f373049d ? objA : Result.m310boximpl(objA);
    }
}
