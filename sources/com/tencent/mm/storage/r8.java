package com.tencent.mm.storage;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r8 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f183761d;

    /* renamed from: e */
    public final /* synthetic */ s8 f183762e;

    /* renamed from: f */
    public int f183763f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8(s8 s8Var, Continuation continuation) {
        super(continuation);
        this.f183762e = s8Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f183761d = obj;
        this.f183763f |= Integer.MIN_VALUE;
        return this.f183762e.c(this);
    }
}
