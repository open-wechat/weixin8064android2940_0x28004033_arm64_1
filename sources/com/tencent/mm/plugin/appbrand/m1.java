package com.tencent.mm.plugin.appbrand;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class m1 extends vh5.d {

    /* renamed from: d */
    public Object f80785d;

    /* renamed from: e */
    public Object f80786e;

    /* renamed from: f */
    public Object f80787f;

    /* renamed from: g */
    public int f80788g;

    /* renamed from: h */
    public /* synthetic */ Object f80789h;

    /* renamed from: i */
    public final /* synthetic */ n1 f80790i;

    /* renamed from: m */
    public int f80791m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(n1 n1Var, Continuation continuation) {
        super(continuation);
        this.f80790i = n1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f80789h = obj;
        this.f80791m |= Integer.MIN_VALUE;
        return this.f80790i.b(null, this);
    }
}
