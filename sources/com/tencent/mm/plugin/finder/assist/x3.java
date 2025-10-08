package com.tencent.mm.plugin.finder.assist;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class x3 extends vh5.d {

    /* renamed from: d */
    public int f97171d;

    /* renamed from: e */
    public Object f97172e;

    /* renamed from: f */
    public Object f97173f;

    /* renamed from: g */
    public /* synthetic */ Object f97174g;

    /* renamed from: h */
    public final /* synthetic */ y3 f97175h;

    /* renamed from: i */
    public int f97176i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(y3 y3Var, Continuation continuation) {
        super(continuation);
        this.f97175h = y3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f97174g = obj;
        this.f97176i |= Integer.MIN_VALUE;
        return this.f97175h.a(0, false, null, this);
    }
}
