package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w8 extends vh5.d {

    /* renamed from: d */
    public Object f111044d;

    /* renamed from: e */
    public Object f111045e;

    /* renamed from: f */
    public Object f111046f;

    /* renamed from: g */
    public /* synthetic */ Object f111047g;

    /* renamed from: h */
    public final /* synthetic */ o9 f111048h;

    /* renamed from: i */
    public int f111049i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(o9 o9Var, Continuation continuation) {
        super(continuation);
        this.f111048h = o9Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f111047g = obj;
        this.f111049i |= Integer.MIN_VALUE;
        return this.f111048h.C3(this);
    }
}
