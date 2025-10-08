package com.tencent.mm.storage;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class p8 extends vh5.d {

    /* renamed from: d */
    public Object f183680d;

    /* renamed from: e */
    public Object f183681e;

    /* renamed from: f */
    public Object f183682f;

    /* renamed from: g */
    public Object f183683g;

    /* renamed from: h */
    public Object f183684h;

    /* renamed from: i */
    public Object f183685i;

    /* renamed from: m */
    public Object f183686m;

    /* renamed from: n */
    public /* synthetic */ Object f183687n;

    /* renamed from: o */
    public final /* synthetic */ s8 f183688o;

    /* renamed from: p */
    public int f183689p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8(s8 s8Var, Continuation continuation) {
        super(continuation);
        this.f183688o = s8Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f183687n = obj;
        this.f183689p |= Integer.MIN_VALUE;
        return this.f183688o.a(this);
    }
}
