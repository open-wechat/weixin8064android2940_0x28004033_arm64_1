package com.tencent.mm.plugin.finder.service;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class u4 extends vh5.d {

    /* renamed from: d */
    public Object f118789d;

    /* renamed from: e */
    public Object f118790e;

    /* renamed from: f */
    public Object f118791f;

    /* renamed from: g */
    public /* synthetic */ Object f118792g;

    /* renamed from: h */
    public final /* synthetic */ v4 f118793h;

    /* renamed from: i */
    public int f118794i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(v4 v4Var, Continuation continuation) {
        super(continuation);
        this.f118793h = v4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f118792g = obj;
        this.f118794i |= Integer.MIN_VALUE;
        return this.f118793h.fa(null, null, null, null, this);
    }
}
