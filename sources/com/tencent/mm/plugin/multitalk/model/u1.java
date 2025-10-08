package com.tencent.mm.plugin.multitalk.model;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class u1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f141344d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f141345e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a2 f141346f;

    /* renamed from: g, reason: collision with root package name */
    public int f141347g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(a2 a2Var, Continuation continuation) {
        super(continuation);
        this.f141346f = a2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f141345e = obj;
        this.f141347g |= Integer.MIN_VALUE;
        return this.f141346f.d(this);
    }
}
